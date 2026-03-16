package com.letcafe.agent;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatModel;
import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CommonAIAgent {

    private final ReactAgent reactAgent;

    public CommonAIAgent() {
        String apiKey = System.getenv("AI_DASHSCOPE_API_KEY");
        log.info("[CommonAIAgent.apiKey] {}", apiKey);
        // 初始化 ChatModel
        DashScopeApi dashScopeApi = DashScopeApi.builder()
                .apiKey(apiKey)
                .build();

        ChatModel chatModel = DashScopeChatModel.builder()
                .dashScopeApi(dashScopeApi)
                .build();
        this.reactAgent = ReactAgent.builder()
                .name("CommonAIAgent")
                .model(chatModel)
                .systemPrompt("你是一个聪明的机器人").build();
    }

    public ReactAgent getInstance() {
        return reactAgent;
    }
}
