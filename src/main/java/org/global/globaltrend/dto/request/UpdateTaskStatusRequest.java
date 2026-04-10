package org.global.globaltrend.dto.request;

import jakarta.validation.constraints.NotNull;

public record UpdateTaskStatusRequest(
        @NotNull(message = "completed is required")
        Boolean completed
) {
}
