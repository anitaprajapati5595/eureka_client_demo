package com.czt.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@SpringBootApplication
@EnableWebMvc
@ComponentScan("com.czt.*")
public class CztFlipFitDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CztFlipFitDemoApplication.class, args);
	}

}
