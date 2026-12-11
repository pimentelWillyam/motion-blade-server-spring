package com.willyam.motionbladeserverspring.health;

public record HealthResponse(
        HEALTH_STATUS status,
        String text
) {
}
