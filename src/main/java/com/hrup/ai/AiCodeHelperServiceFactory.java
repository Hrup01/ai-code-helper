package com.hrup.ai;


import com.hrup.ai.tools.InterviewQuestionTool;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.lang.management.MemoryManagerMXBean;


@Configuration
public class AiCodeHelperServiceFactory {


    @Resource
    private ChatModel qwenChatModel;

    @Resource
    private ContentRetriever contentRetriever;


    @Resource
    private McpToolProvider mcpToolProvider;

    @Resource
    private StreamingChatModel qwenStreamingChatModel;


    @Bean
    public AiCodeHelperService aiCodeHelperService(){
        //会话记忆
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
        AiCodeHelperService build = AiServices.builder(AiCodeHelperService.class)
                .chatMemory(chatMemory)
                .chatModel(qwenChatModel)
                .streamingChatModel(qwenStreamingChatModel)//流式输出
                .chatMemoryProvider(memoryID -> MessageWindowChatMemory.withMaxMessages(10))
                .contentRetriever(contentRetriever)//RAG内容检索增强器
                .tools(new InterviewQuestionTool())//自定义面试题目爬取工具
                .toolProvider(mcpToolProvider)
                .build();
        return build;
    };
}
