# AI 编程小助手 (AI Code Helper)

基于 LangChain4j 和通义千问大模型的智能编程学习助手，专注于为开发者提供编程学习、项目建议、求职面试等全方位的 AI 辅助服务。

## ✨ 主要功能

<img width="958" height="895" alt="image" src="https://github.com/user-attachments/assets/e5c9e66a-dae3-41f1-835d-4979feed0171" />


### 🎯 核心能力
- **智能对话**：基于 LangChain4j 框架，集成通义千问（Qwen-Plus）大模型，支持多轮对话和上下文记忆
- **学习路线规划**：为用户制定清晰的编程学习路径和建议
- **项目学习指导**：提供项目实战建议和技术选型指导
- **求职面试辅导**：
  - 简历优化建议
  - 面试技巧分享
  - 高频面试题搜索（集成面试鸭网站数据）
- **流式响应**：支持实时流式输出，提升交互体验

### 🛠️ 技术特性
- **RAG 检索增强**：内置知识库检索，提供更精准的专业答案
- **MCP 工具调用**：支持 Model Context Protocol，可扩展外部工具
- **输入安全护栏**：内置 Guardrail 机制，确保输入内容安全性
- **会话记忆**：基于 MessageWindowChatMemory 的对话历史管理
- **结构化输出**：支持学习报告等格式化结果生成

## 🏗️ 技术架构

### 后端技术栈
- **框架**：Spring Boot 3.4.5
- **AI 框架**：LangChain4j 1.1.0
- **大模型**：阿里云通义千问（Qwen-Plus + Text-Embedding-v4）
- **数据库**：MySQL + MyBatis
- **连接池**：Druid
- **其他**：Lombok、Jsoup、JUnit5

### 前端技术栈
- **框架**：Vue 3.5.18
- **构建工具**：Vite 7.1.2
- **HTTP 客户端**：Axios 1.11.0

## 📦 技术架构
mermaid graph TD A[Vue.js 前端<br/>- 聊天界面<br/>- 实时流式<br/>- Markdown] --> B[Spring Boot<br/>后端服务<br/>- RESTful API<br/>- SSE 推送]
B --> C[LangChain4j<br/>- AI 服务层<br/>- 工具集成<br/>- 安全防护]

C --> D[通义千问 API<br/>- 对话模型<br/>- 嵌入模型<br/>- 流式输出]
### 架构说明

**前端层**
- Vue 3 + Vite 构建现代化用户界面
- 支持实时流式对话展示
- Markdown 渲染优化阅读体验

**后端服务层**
- Spring Boot 3.4.5 提供 RESTful API
- SSE (Server-Sent Events) 实现流式推送
- 跨域配置支持前后端分离

**AI 服务层**
- LangChain4j 框架集成大模型
- 内置工具调用（面试题搜索等）
- Guardrail 输入安全防护
- RAG 知识库检索增强

**模型层**
- 阿里云通义千问 Qwen-Plus 对话模型
- Text-Embedding-v4 嵌入模型
- 支持流式输出和上下文记忆

### 安装步骤

#### 1. 克隆项目
bash git clone https://github.com/Hrup01/ai-code-helper cd ai-code-helper
#### 2. 启动后端
bash mvn clean install mvn spring-boot:run
#### 配置API密钥
#### 编辑 src/main/resources/application.yml
#### 填入您的通义千问 API 和 Big Model API 密钥
#### 3. 启动前端
bash cd frontend npm install npm run dev
#### 4.访问应用
服务默认运行在：`http://localhost:8080/api`
前端访问地址：`http://localhost:5173`
### 自定义 Guardrail
实现输入安全校验逻辑，参考 `SafeInputGuardrail.java`

### 扩展知识库
在 `src/main/resources/docs/` 目录下添加 Markdown 文档，RAG 会自动索引

## 📝 常见问题

### Q: 如何获取阿里云 API Key？
A: 访问 [阿里云控制台](https://dashscope.console.aliyun.com/) 注册并创建 API Key

### Q: 前端页面无法访问？
A: 检查以下几点：
1. 确认已执行 `npm install`
2. 检查 Vite 是否正常运行
3. 确认后端服务已启动且 CORS 配置正确

### Q: 对话没有上下文记忆？
A: 确保传递相同的 `memoryId` 参数，该参数用于标识同一会话

## 🛣️ 开发路线图

- [x] 基础对话功能
- [x] 流式响应支持
- [x] RAG 知识库检索
- [x] 工具调用（面试题搜索）
- [x] 会话记忆管理
- [ ] 多模态支持（图片理解）
- [ ] 更多实用工具集成
- [ ] 用户认证与权限管理
- [ ] 对话历史记录持久化
- [ ] 性能优化与监控

## 👨‍💻 贡献指南

欢迎提交 Issue 和 Pull Request！

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

## 📄 开源协议

MIT License

## 🙏 致谢

- [LangChain4j](https://github.com/langchain4j/langchain4j)
- [阿里云通义千问](https://www.aliyun.com/product/dashscope)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Vue.js](https://vuejs.org/)
- [面试鸭](https://www.mianshiya.com/)

---

**开发者**：Hrup  
**联系方式**：1448714441@qq.com 
**项目状态**：开发中 🚧

