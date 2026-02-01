package com.ax.ai.axailoveapp.rag;

import jakarta.annotation.Resource;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.TokenCountBatchingStrategy;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.redis.RedisVectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import redis.clients.jedis.JedisPooled;
import redis.clients.jedis.params.ScanParams;

import java.util.List;

@Component
public class LoveAppRagAdvisorSaveInRedis {



    @Resource
    LoveAppMarkDownDocumentLoader loadDocuments;

    @Bean
    public JedisPooled jedisPooled() {
        return new JedisPooled("192.168.177.129", 6379);
    }

    @Bean
    public VectorStore redisVectorStore(JedisPooled jedisPooled,
                                        EmbeddingModel dashscopeEmbeddingModel) {

        RedisVectorStore redisVectorStore = RedisVectorStore.builder(jedisPooled, dashscopeEmbeddingModel)
                .indexName("love_app_vector_index")
                .prefix("custom-prefix")                  // Optional: defaults to "embedding:"
                .metadataFields(                         // Optional: define metadata fields for filtering
                        RedisVectorStore.MetadataField.tag("statue"),
                        RedisVectorStore.MetadataField.tag("fileName"))
                .initializeSchema(true)                   // Optional: defaults to false
                .batchingStrategy(new TokenCountBatchingStrategy()) // Optional: defaults to TokenCountBatchingStrategy
                .build();
        List<Document> documents = loadDocuments.loadDocuments();

        if (isVectorStoreEmpty(jedisPooled)){
            for (int i = 0;i<documents.size();i+=10) {
                int end = Math.min(documents.size(), i + 10);
                redisVectorStore.add(documents.subList(i,end));
            }
        }
        return redisVectorStore;


    }

    private boolean isVectorStoreEmpty(JedisPooled jedisPooled) {

        return jedisPooled.scan("0",
                        new ScanParams().match("love-app-prefix*").count(1)
                )
                .getResult().isEmpty();

    }

}
