package com.example.scopeexplorer.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.example.scopeexplorer.Beans.Ticket;
import com.example.scopeexplorer.Service.GreetingService;


@Configuration
public class ApplicationConfig {
    
     @Bean
    public GreetingService greetingService() {
        return new GreetingService("Welcome to Spring Scope Explorer!");
    }

    @Bean
    @Scope("prototype")
    public Ticket ticket() {
        return new Ticket();
    }

}
