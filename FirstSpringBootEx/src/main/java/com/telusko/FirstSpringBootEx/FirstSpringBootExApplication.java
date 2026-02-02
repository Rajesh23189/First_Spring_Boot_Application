package com.telusko.FirstSpringBootEx;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Date;


@SpringBootApplication
public class FirstSpringBootExApplication {

	public static void main(String[] args) {
		ApplicationContext continer = SpringApplication.run(FirstSpringBootExApplication.class, args);

		//How Get Tge Object
		Dev dev = continer.getBean(Dev.class);
		dev.build();




	}

}
