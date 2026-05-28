package com.mindtrace.dashboard.dto;

public record CourseProgress(
        String name,
        int studyHours,
        int mastery,
        String color
) {
}
