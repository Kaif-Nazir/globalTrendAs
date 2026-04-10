package org.global.globaltrend.model;

import java.time.LocalDateTime;

public record Task(
        long id,
        String title,
        boolean completed,
        LocalDateTime createdAt
) {



}
