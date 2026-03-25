package com.example.edu;

import com.example.edu.model.Calculate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication // lớp cấu hình
public class TrenLopApplication {
	public static void main(String[] args) {
		SpringApplication.run(TrenLopApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(Calculate calculate) {
		return args -> {
			int s = calculate.sum(1, 2);
			System.out.println(s);
		};
	}
}
