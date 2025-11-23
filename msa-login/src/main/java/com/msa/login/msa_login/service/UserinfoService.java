package com.msa.login.msa_login.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.msa.login.msa_login.model.vo.UserinfoVO;
import com.msa.login.msa_login.repository.UserinfoMapper;

@Service
public class UserinfoService {
	
	@Autowired
	UserinfoMapper um;
	
	public UserinfoVO getUserInfo(UserinfoVO requv) {
		System.out.println(requv.getUserNumber());
		return um.getUserInfo(requv.getUserNumber());
	}
}
