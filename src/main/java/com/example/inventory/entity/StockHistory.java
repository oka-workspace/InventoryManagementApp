package com.example.inventory.entity;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 * 子テーブルstock_historiesの1レコードのエンティティ
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockHistory {
	//フィールド
		private int id;						//主キー 履歴ID
		private int itemId;					//外部キー 備品ID
		private String changeType;			//区分（入庫／出庫）
		private int quantity;				//在庫増減数
		private String reason;				//理由・担当者メモ
		private LocalDateTime operatedAt; 	//入出庫実行日時
}
