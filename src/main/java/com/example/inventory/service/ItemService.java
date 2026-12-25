package com.example.inventory.service;

import java.util.List;

import com.example.inventory.entity.Item;
import com.example.inventory.entity.StockHistory;

public interface ItemService {
	// 1. 一覧・条件検索（キーワード、在庫少フラグを受け取り、Itemのリストを返す）
	List<Item> findByCondition(String keyword, Boolean lowStockOnly);
	
	// 2. 詳細取得（IDを受け取り、1件のItemを返す）
	Item findByIdItem(Integer id);
	
	// 3. 新規登録（Itemを受け取る）
	void insertItem(Item item);
	
	// 4. 基本情報更新（Itemを受け取る）
	void updateItem(Item item);
	
	// 5. 在庫数更新＋履歴登録（対象ID、変更後の在庫数や入出庫数、種別、理由などを受け取る）
	void updateStock(Integer itemId, String changeType, Integer quantity, String reason);
	
	// 6. 履歴一覧取得（対象ItemのIDを受け取り、StockHistoryのリストを返す）
	List<StockHistory> findHistoriesByItemId (Integer itemId);
	
	// 7. 削除（IDを受け取る）
	void deleteItem(Integer id);
}
