package com.example.inventory.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
/*
 * 新規登録・編集用フォームクラス
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemForm {
	 //フォームのフィールド
	private Integer id;
	@NotBlank @Size(max = 100)
	private String name;
	@NotNull @Min(0) @Max(99999)
	private Integer stock;
	@NotBlank @Size(max = 50)
	private String location;
	@Size(max = 350)
	private String note;
	
}
