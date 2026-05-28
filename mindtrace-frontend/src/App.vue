<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'

type CourseProgress = {
  name: string
  studyHours: number
  mastery: number
  color: string
}

type StudyTrendPoint = {
  day: string
  hours: number
  focus: number
}

type ReviewTask = {
  title: string
  course: string
  due: string
  priority: string
  completed: boolean
}

type InsightCard = {
  title: string
  value: string
  description: string
  tone: string
}

type DashboardSummary = {
  studentName: string
  totalHours: number
  streakDays: number
  reviewCompletion: number
  weakPointCount: number
  courses: CourseProgress[]
  trends: StudyTrendPoint[]
  tasks: ReviewTask[]
  insights: InsightCard[]
}

const fallbackSummary: DashboardSummary = {
  studentName: '林同学',
  totalHours: 126,
  streakDays: 12,
  reviewCompletion: 82,
  weakPointCount: 5,
  courses: [
    { name: '高级软件设计', studyHours: 34, mastery: 86, color: '#5e8cff' },
    { name: '数据库系统', studyHours: 28, mastery: 74, color: '#43c6ac' },
    { name: '计算机网络', studyHours: 22, mastery: 68, color: '#ffb86b' },
    { name: '算法分析', studyHours: 18, mastery: 61, color: '#ff6b8a' },
  ],
  trends: [
    { day: '周一', hours: 2.5, focus: 72 },
    { day: '周二', hours: 3.0, focus: 76 },
    { day: '周三', hours: 1.8, focus: 63 },
    { day: '周四', hours: 4.2, focus: 88 },
    { day: '周五', hours: 3.4, focus: 81 },
    { day: '周六', hours: 5.0, focus: 91 },
    { day: '周日', hours: 2.6, focus: 70 },
  ],
  tasks: [
    { title: '复盘 Spring Security 认证流程', course: '高级软件设计', due: '今天 20:00', priority: '高', completed: false },
    { title: '整理 SQL 索引错题', course: '数据库系统', due: '明天 10:00', priority: '中', completed: false },
    { title: '完成动态规划薄弱点练习', course: '算法分析', due: '周六', priority: '高', completed: true },
  ],
  insights: [
    { title: '本周节奏', value: '稳定上升', description: '学习时长较上周提升 18%，建议保持晚间固定复盘。', tone: 'blue' },
    { title: '薄弱知识点', value: '事务隔离级别', description: '相关错题出现 4 次，应优先安排一次专题复习。', tone: 'orange' },
    { title: '复习建议', value: '先难后易', description: '优先处理高频错题，再用短任务巩固熟练知识点。', tone: 'green' },
  ],
}

const summary = ref<DashboardSummary>(fallbackSummary)
const apiStatus = ref('正在连接后端')

const maxTrendHours = computed(() => Math.max(...summary.value.trends.map((item) => item.hours)))
const completionText = computed(() => `${summary.value.reviewCompletion}%`)

onMounted(async () => {
  try {
    const response = await fetch('/api/dashboard/summary')
    const result = await response.json()
    summary.value = result.data
    apiStatus.value = '已连接 Spring Boot API'
  } catch {
    apiStatus.value = '使用前端演示数据'
  }
})
</script>

<template>
  <main class="app-shell">
    <aside class="sidebar glass-panel">
      <div class="traffic-lights" aria-hidden="true">
        <span class="red"></span>
        <span class="yellow"></span>
        <span class="green"></span>
      </div>

      <section class="brand">
        <div class="brand-mark">M</div>
        <div>
          <p>MindTrace</p>
          <span>学习轨迹平台</span>
        </div>
      </section>

      <nav class="nav-list" aria-label="主导航">
        <a class="active" href="#">仪表盘</a>
        <a href="#">课程</a>
        <a href="#">错题</a>
        <a href="#">复习计划</a>
        <a href="#">学习报告</a>
      </nav>

      <section class="profile-card">
        <div class="avatar">林</div>
        <div>
          <strong>{{ summary.studentName }}</strong>
          <span>{{ apiStatus }}</span>
        </div>
      </section>
    </aside>

    <section class="workspace">
      <header class="topbar glass-panel">
        <div>
          <span class="eyebrow">今日概览</span>
          <h1>学习轨迹正在变清晰</h1>
        </div>
        <button class="primary-action" type="button">生成复习计划</button>
      </header>

      <section class="metric-grid">
        <article class="metric-card glass-panel">
          <span>累计学习</span>
          <strong>{{ summary.totalHours }}h</strong>
          <p>本学期有效记录</p>
        </article>
        <article class="metric-card glass-panel">
          <span>连续学习</span>
          <strong>{{ summary.streakDays }} 天</strong>
          <p>节奏保持良好</p>
        </article>
        <article class="metric-card glass-panel">
          <span>复习完成率</span>
          <strong>{{ completionText }}</strong>
          <p>高优先级任务需跟进</p>
        </article>
        <article class="metric-card glass-panel">
          <span>薄弱点</span>
          <strong>{{ summary.weakPointCount }}</strong>
          <p>建议本周集中处理</p>
        </article>
      </section>

      <section class="main-grid">
        <article class="trend-panel glass-panel">
          <div class="section-heading">
            <div>
              <span class="eyebrow">学习趋势</span>
              <h2>本周专注时长</h2>
            </div>
            <span class="soft-badge">实时分析</span>
          </div>

          <div class="bar-chart">
            <div v-for="item in summary.trends" :key="item.day" class="bar-item">
              <div class="bar-track">
                <span
                  class="bar-fill"
                  :style="{ height: `${(item.hours / maxTrendHours) * 100}%` }"
                ></span>
              </div>
              <strong>{{ item.hours }}h</strong>
              <span>{{ item.day }}</span>
            </div>
          </div>
        </article>

        <article class="focus-panel glass-panel">
          <div class="section-heading">
            <div>
              <span class="eyebrow">掌握度</span>
              <h2>课程状态</h2>
            </div>
          </div>

          <div class="course-list">
            <div v-for="course in summary.courses" :key="course.name" class="course-row">
              <div class="course-title">
                <span :style="{ background: course.color }"></span>
                <strong>{{ course.name }}</strong>
                <em>{{ course.studyHours }}h</em>
              </div>
              <div class="progress-track">
                <span
                  :style="{ width: `${course.mastery}%`, background: course.color }"
                ></span>
              </div>
              <small>掌握度 {{ course.mastery }}%</small>
            </div>
          </div>
        </article>
      </section>

      <section class="bottom-grid">
        <article class="tasks-panel glass-panel">
          <div class="section-heading">
            <div>
              <span class="eyebrow">复习任务</span>
              <h2>下一步</h2>
            </div>
          </div>

          <div class="task-list">
            <label v-for="task in summary.tasks" :key="task.title" class="task-row">
              <input :checked="task.completed" type="checkbox" />
              <span>
                <strong>{{ task.title }}</strong>
                <small>{{ task.course }} · {{ task.due }}</small>
              </span>
              <em :class="{ high: task.priority === '高' }">{{ task.priority }}</em>
            </label>
          </div>
        </article>

        <article class="insight-panel glass-panel">
          <div class="section-heading">
            <div>
              <span class="eyebrow">智能建议</span>
              <h2>本周洞察</h2>
            </div>
          </div>

          <div class="insight-list">
            <section
              v-for="insight in summary.insights"
              :key="insight.title"
              class="insight-item"
              :class="insight.tone"
            >
              <span>{{ insight.title }}</span>
              <strong>{{ insight.value }}</strong>
              <p>{{ insight.description }}</p>
            </section>
          </div>
        </article>
      </section>
    </section>
  </main>
</template>
