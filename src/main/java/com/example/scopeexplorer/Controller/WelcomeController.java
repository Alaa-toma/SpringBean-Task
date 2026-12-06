package com.example.scopeexplorer.Controller;

import java.util.Map;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.scopeexplorer.Beans.Ticket;
import com.example.scopeexplorer.Service.GreetingService;



@RestController
@RequestMapping("/api")
public class WelcomeController {
    
    private final GreetingService greetingService;
    private final ObjectProvider<Ticket> ticketProvider;

    public WelcomeController(GreetingService greetingService,
                             ObjectProvider<Ticket> ticketProvider) {
        this.greetingService = greetingService;
        this.ticketProvider = ticketProvider;
    }

    @GetMapping("/greeting")
    public Map<String, String> greeting() {
        return Map.of(
            "message", greetingService.greet(),
            "ticket1", ticketProvider.getObject().getId(),
            "ticket2", ticketProvider.getObject().getId() 
        );
    }

}


