package com.example.scopeexplorer.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.scopeexplorer.DTO.ScopeDemoResponse;
import com.example.scopeexplorer.Service.ScopeDemoService;

@RestController
@RequestMapping("/api")
public class ScopeDemoController {
    
     private final ScopeDemoService scopeDemoService;

    public ScopeDemoController(ScopeDemoService scopeDemoService) {
        this.scopeDemoService = scopeDemoService;
    }

    @GetMapping("/scope-demo")
    public ScopeDemoResponse scopeDemo() {
        return scopeDemoService.collectScopeInfo();
    }

}
