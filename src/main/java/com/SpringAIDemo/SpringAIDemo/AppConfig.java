package com.SpringAIDemo.SpringAIDemo;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.redis.RedisVectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import redis.clients.jedis.JedisPooled;

@Configuration
public class AppConfig {

    @Bean
    public JedisPooled jedisPooled(){
        return new JedisPooled("localhost", 6379);
    }

    @Bean
    public JedisConnectionFactory jedisConnectionFactory() {
        RedisStandaloneConfiguration config =
                new RedisStandaloneConfiguration("localhost", 6379);

        return new JedisConnectionFactory(config);
    }
    @Bean
    public VectorStore vectorStore(JedisPooled jedisPooled,EmbeddingModel embeddingModel) {
        /*
        This redis vector requires a JedisPooled bean which contain the redis Connection Details
         */
        return RedisVectorStore.builder(jedisPooled,embeddingModel)
                .indexName("product-index")
                .initializeSchema(true)
                .build();
    }
}
