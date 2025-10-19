package com.example.demo.controller;

import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class NicknameController {
	@GetMapping("nickname")
	public String nicknameTop() {
		return "nickname/index";
	}
	@PostMapping("nickname/result")
	public String nicknameResult(
			@RequestParam String userName,
			@RequestParam String style,
			Model model) {
		
		// 乱数生成器
		Random random = new Random();
		
		// ミステリアス風の例
		String[] prefixes = {"謎の", "影の", "幻の", "神秘の", "秘密の"};
		String[] suffixes = {"X", "シャドウ", "ファントム", "ミスト", "ダーク"};
		
		// random.nextInt()を使ってあだ名をつくる。
		
		//ModelのuserName、styleName、nickNameにそれぞれ設定する。
		
		return "nickname/result";
	}
}
