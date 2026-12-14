package com.boom.boom;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BoomApplication {
    public static void main(String[] args) {
		var ctx = SpringApplication.run(BoomApplication.class, args);
	}
}
