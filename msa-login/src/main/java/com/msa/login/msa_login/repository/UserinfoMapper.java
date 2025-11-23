package com.msa.login.msa_login.repository;

import org.apache.ibatis.annotations.Mapper;

import com.msa.login.msa_login.model.vo.UserinfoVO;

@Mapper
public interface UserinfoMapper {
	
	UserinfoVO getUserInfo(int uv);
}
