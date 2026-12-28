package com.example.inventory.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.inventory.entity.Item;
import com.example.inventory.entity.StockHistory;
import com.example.inventory.form.ItemForm;
import com.example.inventory.helper.ItemHelper;
import com.example.inventory.service.ItemService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/items")
public class ItemController {

	//DI
	private final ItemService itemService;

	//一覧・検索
	@GetMapping
	public String list(Model model,
			@RequestParam(required = false) String keyword,
			@RequestParam(defaultValue = "false") boolean lowStockOnly) {

		//Service層で検索した結果を受け取る
		List<Item> items = itemService.findByCondition(keyword, lowStockOnly);
		//それぞれをモデルに格納する
		model.addAttribute("items", items);
		model.addAttribute("keyword", keyword);
		model.addAttribute("lowStockOnly", lowStockOnly);
		//ビュー名を返す
		return "items/list";
	}

	//新規登録フォーム表示
	@GetMapping("/new")
	public String newForm(Model model) {
		//空のItemインスタンスをモデルに格納
		model.addAttribute("itemForm", new ItemForm());
		//ビュー名を返す
		return "items/form";
	}

	//登録実行
	@PostMapping("/save")
	public String create(@Validated @ModelAttribute ItemForm form,
			BindingResult bindingResult,
			RedirectAttributes attributes) {
		//入力不備があったら、入力画面に戻る
		if (bindingResult.hasErrors()) {
			return "items/form";
		}
		//ヘルパークラスでItemに変換
		Item item = ItemHelper.toEntity(form);
		//Service層に渡して登録する
		itemService.insertItem(item);
		//フラッシュメッセージ
		attributes.addFlashAttribute("message", "備品が追加されました。");
		return "redirect:/items";
	}

	//詳細・履歴一覧
	@GetMapping("/{id}")
	public String detail(@PathVariable Integer id,
			RedirectAttributes attributes, Model model) {
		//Service層から、備品1件を取得する
		Item item = itemService.findByIdItem(id);
		//itemが存在しなかった判定
		if (item == null) {
			attributes.addFlashAttribute("errorMessage", "指定された備品が見つかりません。");
			return "redirect:/items";
		}
		//その備品の履歴を取得する
		List<StockHistory> histories = itemService.findHistoriesByItemId(id);
		//モデルに格納する
		model.addAttribute("item", item);
		model.addAttribute("histories", histories);
		//ビュー名を返す
		return "items/detail";
	}

	//基本情報編集フォーム表示
	@GetMapping("/{id}/edit")
	public String editForm(@PathVariable Integer id,
			RedirectAttributes attributes, Model model) {
		//編集対象を取得
		Item item = itemService.findByIdItem(id);
		//対象が存在していない判定
		if (item == null) {
			attributes.addFlashAttribute("errorMessage", "指定された備品が見つかりません。");
			return "redirect:/items";
		}
		//ヘルパークラスでformに変換
		ItemForm form = ItemHelper.toForm(item);
		//モデルに格納
		model.addAttribute("itemForm", form);
		return "items/form";
	}

	//更新の実行
	@PostMapping("/{id}/edit")
	public String update(@PathVariable Integer id,
			@Validated @ModelAttribute ItemForm form,
			BindingResult bindingResult,
			RedirectAttributes attributes) {
		//エンティティにIDをセットする
		form.setId(id);
		//バリデーション
		if (bindingResult.hasErrors()) {
			return "items/form";
		}
		//ヘルパークラスでItemに変換
		Item item = ItemHelper.toEntity(form);
		//Service層で更新処理をする
		itemService.updateItem(item);
		//更新完了メッセージ
		attributes.addFlashAttribute("message", "備品情報を更新しました。");
		//ビュー名を返す（詳細表示の際、idが必要であるため）
		return "redirect:/items/" + id;
	}

	//入出庫処理（Serviceの在庫数更新）
	@PostMapping("/{id}/stock")
	public String updateStock(@PathVariable Integer id,
			@RequestParam String changeType,
			@RequestParam Integer quantity,
			@RequestParam(required = false) String reason,
			RedirectAttributes attributes) {
		//例外をキャッチするために囲む
		try {
			//Service層の在庫更新と履歴登録を実行
			itemService.updateStock(id, changeType, quantity, reason);
			//成功時メッセージ
			attributes.addFlashAttribute("message", "在庫を更新しました。");
		} catch (IllegalArgumentException e) {
			//Service層で作ったエラーメッセージをエラーによって分岐して表示
			attributes.addFlashAttribute("errorMessage", e.getMessage());
		}
		//ビュー名を返す
		return "redirect:/items/" + id;
	}
	
	//削除処理
	@PostMapping("/{id}/delete")
	public String delete(@PathVariable Integer id,
			RedirectAttributes attributes) {
		//Service層で対象のレコードを削除
		itemService.deleteItem(id);
		//削除完了メッセージ
		attributes.addFlashAttribute("message", "備品を削除しました。");
		//ビュー名を返す
		return "redirect:/items";
	}
}
