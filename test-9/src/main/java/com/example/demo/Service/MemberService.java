package com.example.demo.Service;

import java.sql.Savepoint;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.MemberDTO;
import com.example.demo.Entity.Member;
import com.example.demo.Entity.MemberRole;
import com.example.demo.Repo.MemberRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {
	private final MemberRepository memberRepository;
	private final PasswordEncoder passwordEncoder;
	
	@Transactional
	public Long signup(MemberDTO memberDTO) {
		
		if (memberRepository.findByUsername(memberDTO.getUsername()).isPresent()) { // isPresent() boolean 확인
			throw new IllegalArgumentException("이미 존재하는 사용자입니다.");
		}
		String encodePassword = passwordEncoder.encode(memberDTO.getPassword());
		Member member = Member.builder()
				.username(memberDTO.getUsername())
				.password(encodePassword)
				.memberRole(MemberRole.MEMBER)
				.build();
		
		Member saveMemeber = memberRepository.save(member);
		
		return saveMemeber.getId();
	}
	@Transactional
	public Member login(MemberDTO memberDTO) {
		Member member = memberRepository.findByUsername(memberDTO.getUsername())
				.orElseThrow(() -> new IllegalArgumentException("등록된 사용자가 없습니다."));
		
		if(!passwordEncoder.matches(memberDTO.getPassword(), member.getPassword())) {
			throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
		}
		return member;
	}
}

