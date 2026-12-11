package com.willyam.motionbladeserverspring.health;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/health")
public class HealthController {
    @GetMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    @ResponseBody
    public HealthResponse health() {
        return new HealthResponse(HEALTH_STATUS.ONLINE, "ok");
    }
}
