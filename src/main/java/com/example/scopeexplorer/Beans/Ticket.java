package com.example.scopeexplorer.Beans;

import java.util.UUID;

public class Ticket {
    
    private final String id = UUID.randomUUID().toString();
    public String getId() { return id; }

}
