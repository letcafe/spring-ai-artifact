# Spring AI Artifact - 智能旅游助手

基于 Spring AI 和 Spring Boot 4.x 构建的智能旅游助手应用，集成了 OpenAI（阿里云百炼）大模型和 Spring AI Alibaba Agent Framework，提供智能对话和旅游预订功能。

## 🚀 技术栈

### 核心框架
- **Spring Boot**: 3.5.11
- **Spring AI**: 1.1.2
- **Spring AI Alibaba**: 1.1.2.0
- **Java**: 21

### 主要依赖
- spring-boot-starter-web
- spring-boot-starter-thymeleaf
- spring-ai-starter-model-openai
- spring-ai-alibaba-agent-framework
- Lombok
- FastJSON

### AI 模型
- **模型提供商**: 阿里云百炼 (DashScope)
- **使用模型**: Kimi-K2.5

## 📁 项目结构

```
spring-ai-artifact/
├── src/main/java/com/letcafe/
│   ├── spring_ai_artifact/
│   │   └── SpringAiArtifactApplication.java    # 主启动类
│   ├── agent/
│   │   └── CommonAIAgent.java                  # AI Agent 实现
│   ├── api/http/
│   │   └── IndexController.java                # REST API 控制器
│   └── config/                                 # 配置类
├── src/main/resources/
│   ├── static/                                 # 静态资源
│   ├── templates/                              # Thymeleaf 模板
│   └── application.yaml                        # 应用配置文件
└── pom.xml                                     # Maven 配置
```

## 🎯 核心功能

### 1. AI 智能对话
- 基于 Spring AI Alibaba ReactAgent 实现
- 使用 Kimi-K2.5 大模型
- 系统提示词："你是一个聪明的机器人"

### 2. 旅游服务 API

#### 首页
- `GET /` - 重定向到静态页面 index.html

#### AI 对话接口
- `GET /ai` - 调用 AI Agent 进行智能对话
- 返回 AssistantMessage JSON 数据

#### 旅游目的地查询
- `GET /api/destination?name={name}` - 获取目的地信息
- 返回包含名称、描述、评分、价格等信息

#### 旅游预订
- `POST /api/booking` - 提交旅游预订
- 参数：destination, username, date
- 返回预订成功信息和预订 ID

## ⚙️ 配置说明

### application.yaml 配置

```yaml
spring:
  application:
    name: spring-ai-artifact
  ai:
    openai:
      api-key: sk-sp-3dafe4dfffe04426ac4bbbef46a98181  # 替换为你的 API Key
      base-url: https://coding.dashscope.aliyuncs.com/v1
  chat:
    options:
      model: kimi-k2.5
  autoconfigure:
    exclude:
      - org.springframework.ai.model.openai.autoconfigure.OpenAiAudioSpeechAutoConfiguration
      - org.springframework.ai.model.openai.autoconfigure.OpenAiAudioTranscriptionAutoConfiguration
      - org.springframework.ai.model.openai.autoconfigure.OpenAiImageAutoConfiguration
```

### 重要配置项

1. **API Key**: 需要在阿里云百炼平台申请
2. **Base URL**: 阿里云 DashScope 服务地址
3. **Model**: 使用的 AI 模型（Kimi-K2.5）
4. **Auto Configure Exclude**: 排除不兼容的自动配置类

## 🛠️ 开发与构建

### 环境要求
- JDK 21+
- Maven 3.6+
- 阿里云百炼 API Key

### 本地运行

```bash
# 克隆项目
git clone <repository-url>
cd spring-ai-artifact

# 修改 application.yaml 中的 API Key

# 运行应用
./mvnw spring-boot:run
# 或
mvn spring-boot:run
```

### 打包部署

```bash
# 打包为 WAR 文件
./mvnw clean package
# 或
mvn clean package

# 生成的 WAR 文件位于 target/spring-ai-artifact-0.0.1-SNAPSHOT.war
```

### 部署到 Tomcat

将生成的 WAR 文件部署到 Tomcat 容器：

```bash
# 复制 WAR 文件到 Tomcat webapps 目录
cp target/spring-ai-artifact-0.0.1-SNAPSHOT.war $TOMCAT_HOME/webapps/

# 启动 Tomcat
$TOMCAT_HOME/bin/startup.sh
```

## 🔑 关键特性

### 1. Spring AI 集成
- 使用 OpenAI 兼容接口连接阿里云百炼
- 支持 ChatModel 和 ChatClient
- 集成 ReactAgent 实现智能对话

### 2. RESTful API
- 清晰的 REST 接口设计
- 支持 GET 和 POST 请求
- JSON 格式响应

### 3. Thymeleaf 模板引擎
- 服务端渲染 HTML 页面
- 静态资源自动映射

### 4. Lombok 简化代码
- 自动处理日志、Getter/Setter 等样板代码

## 📝 API 使用示例

### 调用 AI 对话

```bash
curl http://localhost:8080/ai
```

响应示例：
```json
{
  "messageType": "ASSISTANT",
  "content": "你好！我是一个智能旅游助手，很高兴为你服务。",
  "metadata": {}
}
```

### 查询目的地

```bash
curl "http://localhost:8080/api/destination?name=三亚"
```

响应示例：
```json
{
  "name": "三亚",
  "description": "三亚 是一个美丽的旅游目的地！",
  "rating": 4.8,
  "price": "¥8,999 起"
}
```

### 提交预订

```bash
curl -X POST "http://localhost:8080/api/booking?destination=三亚&username=张三&date=2025-02-01"
```

响应示例：
```json
{
  "success": true,
  "message": "预订成功！",
  "bookingId": "BK1738934567890",
  "destination": "三亚",
  "username": "张三",
  "date": "2025-02-01"
}
```

## ⚠️ 注意事项

### 1. API Key 安全
- 不要将真实的 API Key 提交到版本控制系统
- 生产环境建议使用环境变量或配置中心
- 示例：`SPRING_AI_OPENAI_API_KEY=your-api-key`

### 2. 自动配置排除
由于 Spring Boot 4.x 与 Spring AI 1.1.2 的兼容性问题，需要在配置文件中排除以下自动配置类：
- OpenAiAudioSpeechAutoConfiguration
- OpenAiAudioTranscriptionAutoConfiguration
- OpenAiImageAutoConfiguration

### 3. 依赖说明
- 使用 `spring-boot-starter-web` 而非 `spring-boot-starter-webmvc`，以支持 RestClient
- Tomcat 依赖设置为 provided 模式，便于 WAR 包部署

## 🐛 常见问题

### 1. RestClientAutoConfiguration 找不到
**解决方案**: 确保使用 `spring-boot-starter-web` 依赖

### 2. 404 错误
**解决方案**: 检查 templates 目录是否有 HTML 模板文件

### 3. API Key 无效
**解决方案**: 在阿里云百炼平台检查 API Key 是否有效

## 📄 许可证

本项目仅供学习和演示使用

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！

## 📧 联系方式

- 项目作者：letca
- 邮箱：letca@letcafe.com

---

**Have fun with Spring AI! 🎉**
