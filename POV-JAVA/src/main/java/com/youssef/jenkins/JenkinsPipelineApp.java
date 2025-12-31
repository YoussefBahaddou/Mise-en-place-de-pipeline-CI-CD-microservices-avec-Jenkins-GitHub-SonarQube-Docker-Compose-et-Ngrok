package com.youssef.jenkins;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class JenkinsPipelineApp {
    public static void main(String[] arguments) {
        System.out.println("Starting Jenkins Pipeline Demo by Youssef Bahaddou...");
        SpringApplication.run(JenkinsPipelineApp.class, arguments);
    }
}
