package com.example.scopeexplorer.Beans;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component 
@SessionScope 
public class UserPreferences {
    
    private static final Logger log = LoggerFactory.getLogger(UserPreferences.class);
    private final String id = UUID.randomUUID().toString();
    private String theme = "light"; 

    @PostConstruct
    void init() { log.info("[UserPreferences] CREATED id={}", id); }

    @PreDestroy
    void destroy() { log.info("[UserPreferences] DESTROYED id={}", id); }

    public String getId() { return id; }
    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }

}
