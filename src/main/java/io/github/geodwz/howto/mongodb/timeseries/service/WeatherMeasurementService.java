package io.github.geodwz.howto.mongodb.timeseries.service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.InsertManyResult;
import com.mongodb.client.result.InsertOneResult;
import io.github.geodwz.howto.mongodb.timeseries.mapper.WeatherMeasurementMapper;
import io.github.geodwz.howto.mongodb.timeseries.model.WeatherMeasurement;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WeatherMeasurementService {
    private static final Logger logger = LoggerFactory.getLogger(WeatherMeasurementService.class);
    private static final String WEATHER_COLLECTION_NAME = "weather";

    private final MongoDatabase database;

    private WeatherMeasurementService(MongoDatabase database) {
        this.database = database;
    }

    public void write(WeatherMeasurement measurement) {
        MongoCollection<Document> collection = database.getCollection(WEATHER_COLLECTION_NAME);
        InsertOneResult result = collection.insertOne(WeatherMeasurementMapper.toDocument(measurement));
        logger.info("Inserting weather measurement with id {}", result.getInsertedId().asObjectId().getValue());
    }

    public void write( List<WeatherMeasurement> measurements) {
        MongoCollection<Document> collection = database.getCollection(WEATHER_COLLECTION_NAME);
        List<Document> documents = measurements.stream()
                .map(WeatherMeasurementMapper::toDocument)
                .toList();

        InsertManyResult result = collection.insertMany(documents);
        result.getInsertedIds().forEach((index, document) -> {
            logger.info("Inserting weather measurement with index {} - {}: ",index, document.asObjectId().getValue());
        });
    }
}
