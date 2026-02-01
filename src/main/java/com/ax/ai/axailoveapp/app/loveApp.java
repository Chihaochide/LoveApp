package com.ax.ai.axailoveapp.app;

import com.ax.ai.axailoveapp.advisor.MyLoggerAdvisor;
import com.ax.ai.axailoveapp.rag.LoveAppRagAdvisorSaveInRedis;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

@Component
public class loveApp {

    @Resource
    private ChatClient chatClient;

    @Resource
    private VectorStore redisVectorStore;


    public String doChat(String message,String chatId){
        ChatResponse chatResponse = chatClient.prompt()
                .user(message)
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, chatId))
                .advisors(new MyLoggerAdvisor())
                .advisors(new QuestionAnswerAdvisor(redisVectorStore))
                .call()
                .chatResponse();

        return chatResponse.getResult().getOutput().getText();
    }


}
