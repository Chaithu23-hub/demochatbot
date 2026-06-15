package com.chaithu.demochatbot;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemochatbotApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemochatbotApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(ChatClient.Builder chatClientBuilder) {
        return args -> {
            ChatClient chatClient = chatClientBuilder.build();
            String response = chatClient.prompt("Great tell me a joke").call().content();
            System.out.println(response);
        };
    }

}
