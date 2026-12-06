package com.example.scopeexplorer.Service;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.scopeexplorer.Beans.ApplicationInfo;
import com.example.scopeexplorer.Beans.RequestTracker;
import com.example.scopeexplorer.Beans.UserPreferences;
import com.example.scopeexplorer.Beans.UserSessions;
import com.example.scopeexplorer.DTO.ScopeDemoResponse;

@Component 
@Service 
public class ScopeDemoService  {
    
    private final ApplicationInfo applicationInfo;
    private final ObjectProvider<UserSessions> userSessionProvider;
    private final RequestTracker requestTracker;
    private final UserPreferences userPreferences;

    public ScopeDemoService(ApplicationInfo applicationInfo,
                            ObjectProvider<UserSessions> userSessionProvider,
                            RequestTracker requestTracker,
                            UserPreferences userPreferences) {
        this.applicationInfo = applicationInfo;
        this.userSessionProvider = userSessionProvider;
        this.requestTracker = requestTracker;
        this.userPreferences = userPreferences;
    }

    public ScopeDemoResponse collectScopeInfo() {
        return new ScopeDemoResponse(
            applicationInfo.getId(),
            userSessionProvider.getObject().getId(), 
            requestTracker.getId(),
            userPreferences.getId()
        );
    }
}


