package com.ax.ai.axailoveapp.rag;

import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;
import redis.clients.jedis.JedisPooled;

/**
 * 创建自定义的 RAG 检索增强顾问工厂
 */
public class LoveAppRagCustomAdvisorFactory {

    public static Advisor creatLoveAppAagCustomAdvisor(VectorStore vectorStore,String status) {
        Filter.Expression expression = new FilterExpressionBuilder().eq("status", status).build();

        VectorStoreDocumentRetriever documentRetriever = VectorStoreDocumentRetriever.builder()
                .filterExpression(expression)
                .topK(3)
                .similarityThreshold(0.75)
                .build();

        return RetrievalAugmentationAdvisor.builder()
                .documentRetriever(documentRetriever)
                .queryAugmenter(
                        LoveAppContextualQueryAugmenterFactory.createContextualQueryAugmenter(status)
                ).build();

    }
}
