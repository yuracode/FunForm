package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PoemController {
	@GetMapping("poem")
	public String poemTop() {
		return "poem/index";
	}
	@PostMapping("poem/result")
	public String nicknameResult() {
		return "poem/result";
	}
}
