package com.esquire.gameservermanager;

import org.springframework.boot.SpringApplication;

public class TestGameServerManagerApplication {

	public static void main(String[] args) {
		SpringApplication.from(GameServerManagerApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
