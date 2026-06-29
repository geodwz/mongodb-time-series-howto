package io.github.geodwz.howto.mongodb;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import io.github.geodwz.howto.mongodb.timeseries.collection.TimeSeriesCollectionService;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.mongodb.MongoDBContainer;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class TimeSeriesCollectionServiceIT {

    @Autowired
    private TimeSeriesCollectionService service;

    @Autowired
    private static MongoDBContainer mongoDBContainer;

    @Autowired
    private MongoDatabase database;

    @Test
    void createSensorReadingsCollectionIfMissing() {
        service.createSensorReadingsCollectionIfMissing();

        Document document = database.listCollections()
                .filter(new Document("name", "sensor_readings"))
                .first();
        assertNotNull(document);
    }
}