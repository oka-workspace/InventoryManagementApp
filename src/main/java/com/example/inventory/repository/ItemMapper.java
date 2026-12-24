package com.example.inventory.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.inventory.entity.Item;

/*
 * itemsテーブル操作用のmapperインターフェース
 */

@Mapper
public interface ItemMapper {
	//条件検索
	List<Item> selectByCondition(@Param("keyword") String keyword, 
			@Param("lowStockOnly") Boolean lowStockOnly);

	//指定IDで1件取得
	Item selectById(@Param("id") Integer id);

	//新規登録
	void insert(Item item);

	//基本情報更新
	void update(Item item);

	//在庫更新
	void updateStock(@Param("id") Integer id, @Param("newStock") Integer newStock);

	//削除
	void delete(@Param("id") Integer id);
}
