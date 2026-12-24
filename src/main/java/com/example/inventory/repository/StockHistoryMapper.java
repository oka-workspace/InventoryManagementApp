package com.example.inventory.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.inventory.entity.StockHistory;

/*
 * stock_historiesテーブル操作用のmapperインターフェース
 */
@Mapper
public interface StockHistoryMapper {
	
	//入出庫履歴の追加
	void insert(StockHistory stockHistory);
	
	//詳細画面用の履歴一覧取得
	List<StockHistory> selectByItemId(@Param("itemId") Integer itemId);
}