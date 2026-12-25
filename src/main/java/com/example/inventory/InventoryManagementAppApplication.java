package com.example.inventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InventoryManagementAppApplication {

	/*
		// DI
		private final ItemMapper itemMapper;
		private final StockHistoryMapper stockHistoryMapper;
	
		// 【コンストラクタ】ItemMapper と StockHistoryMapper を受け取ってフィールドへ代入する
		public InventoryManagementAppApplication(ItemMapper itemMapper,
				StockHistoryMapper stockHistoryMapper) {
			this.itemMapper = itemMapper;
			this.stockHistoryMapper = stockHistoryMapper;
		}
	*/

	public static void main(String[] args) {
		SpringApplication.run(InventoryManagementAppApplication.class, args)
		//				.getBean(InventoryManagementAppApplication.class).exe()
		;
	}

	/* =========================================================================================	
		疎通確認メソッド
		
		private void exe() {
			//疎通確認テスト開始を出力
			System.out.println("==== Mapper疎通確認テスト開始 ====");
			
			 // 1, 新規登録
			 
			Item item = new Item();
			item.setName("テスト");
			item.setStock(200);
			item.setLocation("テスト");
			item.setNote("テスト");
			itemMapper.insert(item);
			//登録完了と採番IDを出力
			System.out.println("☆=== 登録完了 ===☆");
			System.out.println("採番されたID：" + item.getId());
			
			
			
			  //2, 指定IDで1件取得（itemMapper.selectById(Integer)）
			 
			System.out.println("☆=== 指定IDで1件検索 ===☆");
			Item selectedItem = itemMapper.selectById(item.getId());
			System.out.println(selectedItem);
			//取得したItemのid・name・stockを出力
			System.out.println("取得したItemのid：" + selectedItem.getId());
			System.out.println("取得したItemのname：" + selectedItem.getName());
			System.out.println("取得したItemのstock：" + selectedItem.getStock());
			
			
			
			 // 3, 条件検索（itemMapper.selectByCondition(String, Boolean)）
			
			System.out.println("☆=== 条件検索 ===☆");
			// パターンA：キーワード検索（在庫少フィルタはOFF＝false）
			List<Item> keywordItem = itemMapper.selectByCondition("テスト", false);
			// [println] キーワード検索のヒット件数と、各Itemのid・name・stockを出力する
			System.out.println("キーワード検索の件数：" + keywordItem.size());
			for (Item target : keywordItem) {
				System.out.println("id：" + target.getId() + ", name：" 
						+ target.getName() + ", stock：" + target.getStock());
			}
			
			// パターンB：在庫少フィルタ（キーワード指定＝null、lowStockOnly=true）
			List<Item> lowStockItem = itemMapper.selectByCondition(null, true);
			// [println] 在庫少フィルタのヒット件数と、stock=200のテスト品が混ざっていないか確認する
			System.out.println("在庫少フィルターの件数：" + lowStockItem.size());
			for (Item target : lowStockItem) {
				System.out.println("id：" + target.getId() + ", name：" 
						+ target.getName() + ", stock：" + target.getStock());
			}
			
			// パターンC：条件なし（両方nullで全件取得できるか確認）
			List<Item> allItem = itemMapper.selectByCondition(null, null);
			// [println] 条件なし検索の件数だけ出力する
			System.out.println("条件なし検索の件数：" + allItem.size());
			
			
			
			 // 4, 更新（itemMapper.update(Item) / updateStock(Integer, Integer)
			
			System.out.println("☆=== 基本情報更新 ===☆");
			// [update] 名前・場所・備考などを変えたItemを渡し、再取得して反映を確認する
			Item updateItem = new Item();
			updateItem.setId(item.getId());
			updateItem.setName("基本情報更新テスト");
			updateItem.setLocation("基本情報更新テスト");
			updateItem.setNote("基本情報更新テスト");
			itemMapper.update(updateItem);
			
			// 基本情報更新後に再取得して確認する
			Item afterUpdate = itemMapper.selectById(item.getId());
			System.out.println("基本情報更新後：name = " + afterUpdate.getName() + 
					", location = " + afterUpdate.getLocation() + ", stock = " + afterUpdate.getStock()
					+ ", note = " + afterUpdate.getNote());
			
			System.out.println("☆=== 在庫数更新 ===☆");
			// [updateStock] 対象IDと新しい在庫数を渡し、再取得して反映を確認する
			itemMapper.updateStock(item.getId(), 2000);
			// 在庫数更新後に再取得して確認する（name・location・stock をまとめて出す）
			Item afterUpStock = itemMapper.selectById(item.getId());	
			System.out.println("在庫数更新後：name = " + afterUpStock.getName() + 
					", location = " + afterUpStock.getLocation() + ", stock = " + afterUpStock.getStock());
			
			
			  //5, 履歴の登録と確認（stockHistoryMapper.insert / selectByItemId）
			 
			System.out.println("☆=== 履歴確認 ===☆");
			// [insert] テスト用ItemのIDを紐づけた履歴を1件登録
			StockHistory history1 = new StockHistory();
			history1.setItemId(item.getId());
			history1.setChangeType("テスト入出庫");
			history1.setQuantity(100);
			history1.setReason("履歴テスト1件目");
			stockHistoryMapper.insert(history1);
			//追加した履歴IDの出力
			System.out.println("追加した履歴(1件目)のID：" + history1.getId());
			
			// 【並び順確認用】[insert] テスト用ItemのIDを紐づけた履歴を1件登録
			StockHistory history2 = new StockHistory();
			history2.setItemId(item.getId());
			history2.setChangeType("テスト入出庫2");
			history2.setQuantity(50);
			history2.setReason("履歴テスト2件目");
			stockHistoryMapper.insert(history2);
			//追加した履歴IDの出力
			System.out.println("追加した履歴(2件目)のID：" + history2.getId());
			
			// [selectByItemId] 対象IDの履歴一覧を取得
			List<StockHistory> histories = stockHistoryMapper.selectByItemId(item.getId());
			// 一覧の件数を出力
			System.out.println("取得履歴件数：" + histories.size());
			// 取得した一覧（最新と最古の並び順確認）を出力
			if (!histories.isEmpty()) {
				StockHistory first = histories.get(0);
				StockHistory last = histories.get(histories.size() - 1);
				System.out.println("先頭(最新想定) -> id=" + first.getId() + ", operatedAt=" + first.getOperatedAt());
				System.out.println("末尾(最古想定) -> id=" + last.getId() + ", operatedAt=" + last.getOperatedAt());
			}
			
			
			//6, 削除（itemMapper.delete(Integer) は void）：テスト用Itemを削除する
			System.out.println("☆=== 削除 ===☆");
			// [delete] テスト用ItemのIDを渡して削除を実行する
			itemMapper.delete(item.getId());
			// 削除実行ログと、selectByIdでnullになるかの確認
			System.out.println("削除実行済み：itemId=" + item.getId());
			Item deletedItem = itemMapper.selectById(item.getId());
			System.out.println("削除後の再取得結果（nullならOK）：" + deletedItem);
			
			//疎通確認テスト終了を出力
			System.out.println("==== Mapper疎通確認テスト終了 ====");
		}
	*/

}
