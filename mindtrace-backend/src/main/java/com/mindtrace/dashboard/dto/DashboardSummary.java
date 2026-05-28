package com.mindtrace.dashboard.dto;

import java.util.List;

public record DashboardSummary(
        String studentName,
        int totalHours,
        int streakDays,
        int reviewCompletion,
        int weakPointCount,
        List<CourseProgress> courses,
        List<StudyTrendPoint> trends,
        List<ReviewTask> tasks,
        List<InsightCard> insights
) {
}
