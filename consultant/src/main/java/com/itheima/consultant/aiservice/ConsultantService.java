package com.itheima.consultant.aiservice;


import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

// 声明注解，手动装配方法：
@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT,          // 表示手动装配
        chatModel = "openAiChatModel" ,                      // 指定模型
        streamingChatModel = "openAiStreamingChatModel",
        chatMemory = "chatMemory",       // 配置会话记录对象
        chatMemoryProvider = "chatMemoryProvider" ,       // 配置会话提供者对象，根据memoryId以实现会话隔离
        contentRetriever = "contentRetriever"  ,        // 配置向量数据库检索对象
        tools = "reservationTool"
)
// 自动注释方法：
// @AiService
public interface ConsultantService {
    /**
     * 用于聊天
     * @param message
     * @return
     */
    // public String chat(String message);
    // 角色预设：
    // @SystemMessage("你是高考志愿填报助手。")
    @SystemMessage(fromResource = "system.txt")
    // @UserMessage("你是我的朋友，人间富贵花那一款！！！{{it}}")        // 这个必须写it
    public Flux<String> chat(@MemoryId String memoryId, @UserMessage String message);

}
