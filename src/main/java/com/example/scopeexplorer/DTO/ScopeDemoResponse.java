package com.example.scopeexplorer.DTO;

public record ScopeDemoResponse(
    String applicationInfoId,
    String userSessionId,
    String requestTrackerId,
    String userPreferencesId) {}