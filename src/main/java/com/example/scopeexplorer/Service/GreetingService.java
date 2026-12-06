package com.example.scopeexplorer.Service;

public class GreetingService {
    
    private final String welcomeMessage;

    public GreetingService(String welcomeMessage) {
        this.welcomeMessage = welcomeMessage;
    }
    public String greet() { return welcomeMessage; }

}
