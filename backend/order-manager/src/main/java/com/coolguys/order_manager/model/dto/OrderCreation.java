package com.coolguys.order_manager.model.dto;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

@Builder
public record OrderCreation(
    List<Long> userIds,

    @NotEmpty(message = "Start date is required")
    LocalDateTime startDate,

    @NotEmpty(message = "End date is required")
    LocalDateTime endDate,

    @NotEmpty(message = "Event ID is required")
    Long eventId
) {
    
}
