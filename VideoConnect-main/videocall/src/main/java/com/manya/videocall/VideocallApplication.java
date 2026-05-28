package com.samarth.videocall;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class VideocallApplication {

	public static void main(String[] args) {
		SpringApplication.run(VideocallApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(
			UserService service) {
		return args -> {
			service.register(new User("Samarth", "sam@mail.com", "aaa", "online"));
			service.register(new User("Rahul", "rahul@mail.com", "aaa", "online"));
			service.register(new User("karan", "karan@mail.com", "aaa", "online"));
		};
	}

}
