package com.example.inventory.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.example.inventory.service.ItemService;

/*
 * コントローラー層のテストクラス
 */
@ExtendWith(MockitoExtension.class)
public class ItemControllerTest {
	 	//モックのItemServiceを準備
		@Mock
		private ItemService itemService;
		//モックのインジェクション先を準備
		@InjectMocks
		private ItemController itemController;
		//偽のHTTPリクエストを投げるためのモックの入れ物を準備
		private MockMvc mockMvc;
		
		// テストメソッドが実行されるたびに、MockMvc をまっさらな状態で作り直す（前テストの影響を残さないため）
		@BeforeEach
		// テスト用の前処理メソッド（@Test の前に毎回自動で呼ばれる）
		void setUp() {
			// HTML（Thymeleaf）を探さず、ItemController 単体だけを相手にする MockMvc を組み立てて代入する
			mockMvc = MockMvcBuilders.standaloneSetup(itemController).build();
		}

		// 一覧画面のリクエスト（GET /items）がエラーにならず通るか確かめる正常系テスト
		@Test
		// テストメソッド名。mockMvc.perform(...) が例外を投げる可能性があるため throws Exception を付ける
		void list_returnOk() throws Exception {
			// DBを触らない偽物の itemService に「(null, false) で呼ばれたら空リストを返して」と仮の返事を仕込む
			when(itemService.findByCondition(null, false)).thenReturn(List.of());
			// 偽の GET /items を送り、HTTP ステータスが 200 OK かどうかを判定する
			mockMvc.perform(get("/items")).andExpect(status().isOk());
		}

		//存在しないIDでリダイレクトされるかのテスト
		@Test
		void detail_notFoundRedirects() throws Exception {
			//存在しないID(999)が呼ばれたら、nullを返すスタブ
			when(itemService.findByIdItem(999)).thenReturn(null);
			//偽のGET /items/999を送り、リダイレクトされるかどうか
			mockMvc.perform(get("/items/999")).andExpect(status().is3xxRedirection())
			.andExpect(redirectedUrl("/items"));
		}
		
		//新規登録で入力エラーがあった時のテスト
		@Test
		void save_validationError_doesNotCallService() throws Exception {
			//空文字、未入力のパラメーターをつけて送る
			mockMvc.perform(post("/items/save").param("name", "")).andExpect(status().isOk())
					.andExpect(view().name("items/form")).andExpect(model().hasErrors());
			verifyNoInteractions(itemService);
		}
}
