package com.example.demo.Controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.DTO.MemberDTO;
import com.example.demo.Entity.Member;
import com.example.demo.Service.MemberService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MemberController {
	
	private final MemberService memberService;
	
	@GetMapping("/")
	public String home(Model model) {
		return "home";
	}
	@GetMapping("users/signup")
	public String signUpForm(Model model) {
		model.addAttribute("user", new MemberDTO());
		return "users/signup";
	}
	@PostMapping("users/signup")
	public String signUp (MemberDTO memberDTO) {
		try {
			memberService.signup(memberDTO);
			return "redirect:/users/login";
		} catch (IllegalArgumentException e) {
			// TODO: handle exception
			return "redirect:/users/signup";
		}
	}
	
	@GetMapping("users/login")
	public String loginForm(Model model, MemberDTO memberDTO) {
		model.addAttribute("username", memberDTO.getUsername());
		model.addAttribute("password", memberDTO.getPassword());
		return "/users/login-form";
	}
	
	@PostMapping("users/login")
	public String login (MemberDTO memberDTO) {
		try {
			memberService.login(memberDTO);
			
			return "redirect:/";
			
		} catch (IllegalArgumentException e) {
			// TODO: handle exception
			return "redirect:/users/signup";
		}
	}
}
