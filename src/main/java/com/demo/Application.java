package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 启动入口
 *
 * @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
 * 三个注解的复合，是 Spring Boot 的核心。
 */
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
        System.out.println("\n==========================================");
        System.out.println("  Student Management API 已启动");
        System.out.println("  http://localhost:8080/api/students");
        System.out.println("==========================================\n");
    }
}
