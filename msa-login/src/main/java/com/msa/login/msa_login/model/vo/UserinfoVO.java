package com.msa.login.msa_login.model.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter // getter, setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserinfoVO {
	
//	public UserinfoVO(int userNumber, String userName, String userPassword) {
//		super();
//		this.userNumber = userNumber;
//		this.userName = userName;
//		this.userPassword = userPassword;
//	}

	private int userNumber;
	private String userName;
	private String userPassword;
	
	@Getter
	@Builder
	public static class Request {
		int userNumber;
	}
	
	@Getter
	@Builder
	public static class Response {
		int userNumber;
		String userName;
		String userPassword;
	}
	
	public static UserinfoVO.Response of(UserinfoVO userinfoVO) {
		return Response.builder().userNumber(userinfoVO.getUserNumber())
			.userName(userinfoVO.getUserName())
			.userPassword(userinfoVO.getUserPassword())
			.build();
	}
}
