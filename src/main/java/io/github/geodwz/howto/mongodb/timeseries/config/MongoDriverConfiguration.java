package io.github.geodwz.howto.mongodb.timeseries.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MongoDriverConfiguration {

    @Bean
    MongoClient mongoClient(@Value("${app.mongodb.uri}") String uri) {
        return MongoClients.create(uri);
    }

    @Bean
    MongoDatabase mongoDatabase(
            MongoClient mongoClient,
            @Value("${app.mongodb.database}") String databaseName
    ) {
        return mongoClient.getDatabase(databaseName);
    }
}