package com.example.inventory.helper;

import com.example.inventory.entity.Item;
import com.example.inventory.form.ItemForm;

/*
 * ItemエンティティとFormをつなぐヘルパークラス
 */

public class ItemHelper {
	/*
	 * Itemへの変換
	 */
	public static Item toEntity(ItemForm form) {
		if (form == null) {
			return null;
		}
		Item item = new Item();
		if (form.getId() != null) {
			item.setId(form.getId());
		}
		item.setName(form.getName());
		item.setStock(form.getStock());
		item.setLocation(form.getLocation());
		item.setNote(form.getNote());
		return item;
	}
	
	/*
	 * ItemFormへの変換
	 */
	public static ItemForm toForm(Item item) {
		if (item == null) {
			return null;
		}
		ItemForm form = new ItemForm();
		form.setId(item.getId());
		form.setName(item.getName());
		form.setStock(item.getStock());
		form.setLocation(item.getLocation());
		form.setNote(item.getNote());
		return form;
	}
}
