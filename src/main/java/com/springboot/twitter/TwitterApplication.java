package com.springboot.twitter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TwitterApplication {

    public static void main(String[] args) {
        System.out.println("hello world");
        SpringApplication.run(TwitterApplication.class, args);
    }
}
