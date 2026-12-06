package com.example.scopeexplorer.Beans;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component 
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)

public class UserSessions {
    private static final Logger log = LoggerFactory.getLogger(UserSessions.class);
    private final String id = UUID.randomUUID().toString();

    @PostConstruct
    void init() { log.info("[UserSession] CREATED id={}", id); }

    @PreDestroy
    void destroy() { log.info("[UserSession] DESTROYED id={}", id); } // لن تُطبع أبداً!

    public String getId() { return id; }
}
