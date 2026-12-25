package com.example.inventory.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.inventory.entity.Item;
import com.example.inventory.entity.StockHistory;
import com.example.inventory.repository.ItemMapper;
import com.example.inventory.repository.StockHistoryMapper;

@Service
public class ItemServiceImpl implements ItemService {

	//DI
	private final ItemMapper itemMapper;
	private final StockHistoryMapper stockHistoryMapper;

	//コンストラクタ
	public ItemServiceImpl(ItemMapper itemMapper,
			StockHistoryMapper stockHistoryMapper) {
		this.itemMapper = itemMapper;
		this.stockHistoryMapper = stockHistoryMapper;
	}

	@Override
	public List<Item> findByCondition(String keyword, Boolean lowStockOnly) {
		return itemMapper.selectByCondition(keyword, lowStockOnly);
	}

	@Override
	public Item findByIdItem(Integer id) {
		return itemMapper.selectById(id);
	}

	@Override
	public void insertItem(Item item) {
		itemMapper.insert(item);
	}

	@Override
	public void updateItem(Item item) {
		itemMapper.update(item);
	}

	@Override
	@Transactional
	public void updateStock(Integer itemId, String changeType,
			Integer quantity, String reason) {
		
		//itemIdで取得し、代入
		Item item = itemMapper.selectById(itemId);
		//item_idがあるかどうか。無かったら、例外投げる
		if (item == null) {
			throw new IllegalArgumentException("対象の備品データがありません。");
		}
		
		//quantity(増減数)がnullではない。かつ、1以上の整数。
		//もしそうなら例外を投げる
		if (quantity == null || quantity < 1) {
			throw new IllegalArgumentException("数量は、1以上の整数を指定してください。");
		}
		
		/*
		 * 入出庫区分ごとの在庫数の確認とnewStockの計算
		 */
		//現在の在庫数を取得して代入
		int currentStock = item.getStock();
		//新しい在庫数
		int newStock;
		//区分が"入庫"、"出庫"以外の判定と、入庫なら加算、出庫なら減算の判定。
		//また、出庫時の条件「現在の在庫数＜増減数(quantity)」の判定。
		if ("入庫".equals(changeType)) {
			newStock = currentStock + quantity;
		} else if ("出庫".equals(changeType)) {
			if (currentStock < quantity) {
				throw new IllegalArgumentException("在庫数不足です。現在の在庫：" + currentStock);
			}
			newStock = currentStock - quantity;
		} else {
			throw new IllegalArgumentException("存在しない不正な区分です。");
		}
		
		//itemsテーブルを更新する
		itemMapper.updateStock(itemId, newStock);
		
		//stock_historiesテーブルに履歴を登録する
		StockHistory history = new StockHistory();
		//各履歴の値をセット
		history.setItemId(itemId);
		history.setChangeType(changeType);
		history.setQuantity(quantity);
		history.setReason(reason);
		//セットしたインスタンスを登録する
		stockHistoryMapper.insert(history);
	}

	@Override
	public List<StockHistory> findHistoriesByItemId(Integer itemId) {
		return stockHistoryMapper.selectByItemId(itemId);
	}

	@Override
	public void deleteItem(Integer id) {
		itemMapper.delete(id);
	}

}
