package com.msa.login.msa_login.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {
	
	private Info apiInfo() {
		return new Info()
			.title("login swagger")
			.description("로그인 스웨거 추후 compose.ymal 에서 수정")
			.version("1.0.0");
	}
	
	@Bean
	public OpenAPI openAPI() {
		return new OpenAPI()
				.components(new Components())
				.info(apiInfo());
	}
}
