package com.mindtrace.dashboard;

import com.mindtrace.dashboard.dto.CourseProgress;
import com.mindtrace.dashboard.dto.DashboardSummary;
import com.mindtrace.dashboard.dto.InsightCard;
import com.mindtrace.dashboard.dto.ReviewTask;
import com.mindtrace.dashboard.dto.StudyTrendPoint;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    public DashboardSummary getSummary() {
        return new DashboardSummary(
                "林同学",
                126,
                12,
                82,
                5,
                List.of(
                        new CourseProgress("高级软件设计", 34, 86, "#5e8cff"),
                        new CourseProgress("数据库系统", 28, 74, "#43c6ac"),
                        new CourseProgress("计算机网络", 22, 68, "#ffb86b"),
                        new CourseProgress("算法分析", 18, 61, "#ff6b8a")
                ),
                List.of(
                        new StudyTrendPoint("周一", 2.5, 72),
                        new StudyTrendPoint("周二", 3.0, 76),
                        new StudyTrendPoint("周三", 1.8, 63),
                        new StudyTrendPoint("周四", 4.2, 88),
                        new StudyTrendPoint("周五", 3.4, 81),
                        new StudyTrendPoint("周六", 5.0, 91),
                        new StudyTrendPoint("周日", 2.6, 70)
                ),
                List.of(
                        new ReviewTask("复盘 Spring Security 认证流程", "高级软件设计", "今天 20:00", "高", false),
                        new ReviewTask("整理 SQL 索引错题", "数据库系统", "明天 10:00", "中", false),
                        new ReviewTask("完成动态规划薄弱点练习", "算法分析", "周六", "高", true)
                ),
                List.of(
                        new InsightCard("本周节奏", "稳定上升", "学习时长较上周提升 18%，建议保持晚间固定复盘。", "blue"),
                        new InsightCard("薄弱知识点", "事务隔离级别", "相关错题出现 4 次，应优先安排一次专题复习。", "orange"),
                        new InsightCard("复习建议", "先难后易", "优先处理高频错题，再用短任务巩固熟练知识点。", "green")
                )
        );
    }
}
