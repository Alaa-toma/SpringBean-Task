package com.example.scopeexplorer.Beans;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component 
@RequestScope 
public class RequestTracker {
    
    private static final Logger log = LoggerFactory.getLogger(RequestTracker.class);
    private final String id = UUID.randomUUID().toString();

    @PostConstruct
    void init() { log.info("[RequestTracker] CREATED id={}", id); }

    @PreDestroy
    void destroy() { log.info("[RequestTracker] DESTROYED id={}", id); }

    public String getId() { return id; }

}
