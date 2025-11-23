package com.msa.login.msa_login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.msa.login.msa_login.model.vo.UserinfoVO;
import com.msa.login.msa_login.service.UserinfoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@Tag(name = "유저 로그인 정보", description = "유저 msa 프로젝트 로그인 with mybatis")
public class UserinfoController {
	
	@Autowired
	UserinfoService us;
	
	@Operation(summary = "유저 정보 조회", description = "유저의 정보를 조회합니다.")
	@PostMapping("/getUserInfo")
	public ResponseEntity<UserinfoVO> getUserInfo(UserinfoVO uv, HttpServletRequest req, HttpServletResponse res) {
		return new ResponseEntity<UserinfoVO>(us.getUserInfo(uv), HttpStatusCode.valueOf(200)); 
	}
}
