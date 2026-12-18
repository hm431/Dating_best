package com.coolguys.order_manager.model.dto;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;

@Builder
public record OrderModification(
    List<Long> userIds,

    LocalDateTime startDate,

    LocalDateTime endDate,

    @NotEmpty(message = "Event ID is required")
    Long eventId
) {
    
}
