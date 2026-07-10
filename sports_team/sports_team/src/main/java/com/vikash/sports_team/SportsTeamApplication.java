package com.vikash.sports_team;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class SportsTeamApplication {

	public static void main(String[] args) {
		SpringApplication.run(SportsTeamApplication.class, args);
	}

}
