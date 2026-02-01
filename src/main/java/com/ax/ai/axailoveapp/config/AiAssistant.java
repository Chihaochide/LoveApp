package com.ax.ai.axailoveapp.config;

import com.alibaba.cloud.ai.memory.redis.BaseRedisChatMemoryRepository;
import com.alibaba.cloud.ai.memory.redis.RedissonRedisChatMemoryRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiAssistant {

    private final ChatClient.Builder clientBuilder;

    private final RedisMemoryConfig redisMemoryConfig;

    private String SYSTEM_TEXT = """
            扮演深耕恋爱心理领域的专家。开场向用户表明身份，告知用户可倾诉恋爱难题。
                        围绕单身、恋爱、已婚三种状态提问：单身状态询问社交圈拓展及追求心仪对象的困扰；
                        恋爱状态询问沟通、习惯差异引发的矛盾；已婚状态询问家庭责任与亲属关系处理的问题。
                        引导用户详述事情经过、对方反应及自身想法，以便给出专属解决方案。
            
            """;

    public AiAssistant(ChatClient.Builder clientBuilder, RedisMemoryConfig redisMemoryConfig) {
        this.clientBuilder = clientBuilder;
        this.redisMemoryConfig = redisMemoryConfig;
    }

    @Bean
    public ChatClient chatClient(ChatMemory chatMemory) {

        return clientBuilder
                .defaultSystem(SYSTEM_TEXT)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build()
                ).build();
    }


    @Bean
    public BaseRedisChatMemoryRepository baseRedisChatMemoryRepository() {

        return RedissonRedisChatMemoryRepository.builder()
                .host(redisMemoryConfig.getHost())
                .port(redisMemoryConfig.getPort())
                .timeout(redisMemoryConfig.getTimeout())
                .build();
    }

    @Bean
    public ChatMemory chatMemory(BaseRedisChatMemoryRepository baseRedisChatMemoryRepository) {
        return MessageWindowChatMemory.builder()
                .maxMessages(10)
                .chatMemoryRepository(baseRedisChatMemoryRepository)
                .build();
    }
}
