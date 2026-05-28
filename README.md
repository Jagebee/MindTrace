# MindTrace 智能学习轨迹与复习规划平台

MindTrace 是面向高校学生的企业级学习过程管理系统，当前仓库已搭建前后端基础框架。

## 项目结构

- `mindtrace-backend`：Spring Boot 后端工程。
- `mindtrace-frontend`：Vue 3 + TypeScript 前端工程。
- `MindTrace需求分析文档.md`：项目需求分析文档。

## 当前已实现

- 后端 Spring Boot 基础工程。
- 后端统一响应结构。
- 后端仪表盘示例接口：`GET /api/dashboard/summary`。
- 后端跨域与临时开放访问配置。
- 前端 macOS 风格玻璃拟态仪表盘。
- 前端学习趋势、课程掌握度、复习任务、智能建议展示。
- 前端支持连接后端接口，接口不可用时自动使用演示数据。

## 本地运行

### 启动后端

```bash
cd mindtrace-backend
./mvnw spring-boot:run
```

后端默认运行在：

```text
http://localhost:8080
```

### 启动前端

```bash
cd mindtrace-frontend
npm install
npm run dev
```

前端默认运行在：

```text
http://localhost:5173
```

## 后续开发建议

- 将当前内存示例数据替换为 MySQL 持久化数据。
- 增加用户注册登录、JWT 鉴权和角色权限。
- 增加课程、知识点、学习记录、错题、复习计划等 CRUD 接口。
- 引入 ECharts 完成更复杂的数据可视化。
- 接入大模型 API 生成学习建议，并保留规则建议作为降级方案。

