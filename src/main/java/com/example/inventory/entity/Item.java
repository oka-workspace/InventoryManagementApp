package com.example.inventory.entity;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 * 親テーブルItemsの1レコードのエンティティ
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Item {
	//フィールド
	private int id;						//主キー
	private String name;				//備品名
	private int stock;					//備品現在在庫数
	private String location;			//保管場所
	private String note;				//備考（発注先URLや型番など）
	private LocalDateTime createdAt; 	//作成日時
	private LocalDateTime updatedAt; 	//最終更新日時
}
