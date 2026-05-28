package com.mindtrace.dashboard.dto;

public record ReviewTask(
        String title,
        String course,
        String due,
        String priority,
        boolean completed
) {
}
