package com.leeji.commercelab.global.health;

import com.leeji.commercelab.global.api.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class HealthController {

    @GetMapping("/health")
    public ApiResponse<HealthResponse> health() {
        return ApiResponse.success(new HealthResponse("UP", LocalDateTime.now()));
    }

    public record HealthResponse(String status, LocalDateTime checkedAt) {
    }
}

