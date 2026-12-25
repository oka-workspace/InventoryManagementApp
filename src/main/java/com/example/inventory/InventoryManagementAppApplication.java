package com.example.inventory;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.inventory.entity.Item;
import com.example.inventory.entity.StockHistory;
import com.example.inventory.service.ItemService;
import com.example.inventory.service.ItemServiceImpl;

@SpringBootApplication
public class InventoryManagementAppApplication {

	private final ItemServiceImpl itemServiceImpl;
	// DI
	private final ItemService service;

	// コンストラクタ
	public InventoryManagementAppApplication(ItemService service, ItemServiceImpl itemServiceImpl) {
		this.service = service;
		this.itemServiceImpl = itemServiceImpl;
	}

	public static void main(String[] args) {
		SpringApplication.run(InventoryManagementAppApplication.class, args)
				.getBean(InventoryManagementAppApplication.class).exe();
	}

	/*
	 * Service層の疎通確認テスト
	 */

	public void exe() {

		//=== 一覧・条件検索(2パターン) ===
		//全件検索
		List<Item> allItems = service.findByCondition(null, false);
		//出力
		System.out.println("全ての件数：" + allItems.size());

		//在庫フィルタあり検索
		List<Item> lowStockItems = service.findByCondition(null, true);
		//出力
		System.out.println("在庫少の件数：" + lowStockItems.size());

		//=== 詳細取得(id = 1)null判定もする。===
		Item item = service.findByIdItem(1);
		//出力
		System.out.println("[ID 1]：" + (item != null ? item.getName() + " / stock=" + item.getStock() : "該当なし"));

		//=== 履歴一覧取得 ===
		List<StockHistory> histories = service.findHistoriesByItemId(1);
		//出力
		System.out.println("[ID=1 履歴件数] " + histories.size());
		for (StockHistory h : histories) {
			System.out.println("  - " + h.getChangeType() + " " + h.getQuantity() + " (" + h.getReason() + ")");
		}

		// === 在庫数更新＋履歴登録 ===
		//入庫の場合の、正常系テスト
		//更新前の在庫と履歴件数を取得
		Item beforeItem = service.findByIdItem(1);
		int beforeHistoryCount = service.findHistoriesByItemId(1).size();
		//出力
		System.out.println("[入庫前] stock=" + beforeItem.getStock() + ", 履歴件数=" + beforeHistoryCount);

		//入庫をテスト実行（ID=1 に +5）
		service.updateStock(1, "入庫", 5, "Serviceのテスト：入庫");

		//更新後の在庫と履歴を取得
		Item afterItem = service.findByIdItem(1);
		List<StockHistory> afterHistories = service.findHistoriesByItemId(1);
		//出力
		System.out.println("[入庫後] stock=" + afterItem.getStock() + ", 履歴件数=" + afterHistories.size());
		System.out.println("[最新履歴] " + afterHistories.get(0).getChangeType() + " " + afterHistories.get(0).getQuantity()
				+ " (" + afterHistories.get(0).getReason() + ")");

		//出庫の場合の、正常系テスト
		//出庫前の在庫と履歴件数を取得
		Item beforeOut = service.findByIdItem(1);
		int beforeOutHistoryCount = service.findHistoriesByItemId(1).size();
		//出力
		System.out.println("[出庫前] stock=" + beforeOut.getStock() + ", 履歴件数=" + beforeOutHistoryCount);

		//出庫をテスト実行（ID=1 から -3）
		service.updateStock(1, "出庫", 3, "Serviceのテスト：出庫");

		//出庫後の在庫と履歴を取得
		Item afterOut = service.findByIdItem(1);
		List<StockHistory> afterOutHistories = service.findHistoriesByItemId(1);
		//出力
		System.out.println("[出庫後] stock=" + afterOut.getStock() + ", 履歴件数=" + afterOutHistories.size());
		System.out.println("[最新履歴] " + afterOutHistories.get(0).getChangeType() + " "
				+ afterOutHistories.get(0).getQuantity() + " (" + afterOutHistories.get(0).getReason() + ")");

		//異常系のテスト【在庫不足】
		service.updateStock(1, "出庫", 999, "異常系テスト：在庫不足");

		//異常系のテスト【存在しないID】
		service.updateStock(999999, "入庫", 1, "異常系テスト：存在しないID");

		//異常系のテスト【不正な増減数（quantity）】
		//quantityが0の時
		service.updateStock(1, "入庫", 0, "異常系テスト：増減0");
		//quantityが負の数の時
		service.updateStock(1, "入庫", -1, "異常系テスト：負の数");
		//quantityがnullの時
		service.updateStock(1, "入庫", null, "異常系テスト：増減値null");

		//異常系のテスト【存在しない区分】
		service.updateStock(1, "返品", 1, "異常系テスト：存在しない区分");

		//=== 登録→更新→削除のテスト ===
		Item newItem = new Item();
		//テストデータのセット
		newItem.setName("Serviceテスト用");
		newItem.setStock(10);
		newItem.setLocation("保管場所：テスト用");
		newItem.setNote("Serviceのテスト用：登録");
		//登録実行
		service.insertItem(newItem);
		//確認用出力
		System.out.println("[登録テスト後のID]：" + newItem.getId());

		//テストデータの更新
		newItem.setLocation("更新テスト保管場所");
		newItem.setStock(20);
		//更新実行
		service.updateItem(newItem);
		//確認用出力
		System.out.println("[更新テスト後のID]：" + service.findByIdItem(newItem.getId()).getId());
		System.out.println("[更新テスト後のLocation] " + service.findByIdItem(newItem.getId()).getLocation());
		System.out.println("[更新テスト後のstock] " + service.findByIdItem(newItem.getId()).getStock());
		//削除
		service.deleteItem(newItem.getId());
		//確認用出力
		System.out.println("削除テスト後：" + service.findByIdItem(newItem.getId()));

	}

}
