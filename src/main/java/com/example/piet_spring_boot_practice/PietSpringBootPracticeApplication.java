package com.example.piet_spring_boot_practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/*

#spring.cache.type=redis
#spring.cache.redis.cache-null-values=true
#spring.cache.redis.time-to-live=40000
 */

@SpringBootApplication
@EnableCaching
public class PietSpringBootPracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(PietSpringBootPracticeApplication.class, args);
	}

}
