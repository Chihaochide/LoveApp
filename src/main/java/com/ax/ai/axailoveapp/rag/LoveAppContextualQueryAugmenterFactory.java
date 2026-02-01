package com.ax.ai.axailoveapp.rag;

import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;

import java.util.Map;

public class LoveAppContextualQueryAugmenterFactory {

    public static ContextualQueryAugmenter createContextualQueryAugmenter(String status) {
        PromptTemplate promptTemplate =new PromptTemplate("""
                你应该输出下面的内容：
                                抱歉，我只能回答{status}相关的问题，别的没办法帮到您哦，
                                有问题可以联系编程导航客服 https://codefather.cn
                
                """);


        String reWrite = promptTemplate.render(Map.of("status", status));

        PromptTemplate promptTemplate1 = new PromptTemplate(reWrite);

        return ContextualQueryAugmenter.builder()
                .emptyContextPromptTemplate(promptTemplate1)
                .allowEmptyContext(false) // 不允许空上下文  含义：不允许在没有背景资料的情况下回答。
                .build();


    }


}