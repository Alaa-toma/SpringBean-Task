package com.example.scopeexplorer.Beans;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

// singleton - object for application 

@Component 
public class ApplicationInfo {
    
     private static final Logger log = LoggerFactory.getLogger(ApplicationInfo.class);

    private final String id = UUID.randomUUID().toString();
    private final String appName = "Scope Explorer";

    @PostConstruct
    void init() { log.info("[ApplicationInfo] CREATED id={}", id); }

    @PreDestroy
    void destroy() { log.info("[ApplicationInfo] DESTROYED id={}", id); }

    public String getId() { return id; }
    public String getAppName() { return appName; }

}
