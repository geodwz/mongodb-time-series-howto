package io.github.geodwz.howto.mongodb.timeseries.collection;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import com.mongodb.client.model.TimeSeriesGranularity;
import com.mongodb.client.model.TimeSeriesOptions;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;
import java.util.stream.StreamSupport;

@Service
public class TimeSeriesCollectionService {

    private static final String SENSOR_READINGS = "sensor_readings";

    private final MongoDatabase database;

    public TimeSeriesCollectionService(MongoDatabase database) {
        this.database = database;
    }

    public void createSensorReadingsCollectionIfMissing() {
        if (collectionExists(SENSOR_READINGS)) {
            return;
        }

        var timeSeriesOptions = new TimeSeriesOptions("timestamp")
                .metaField("metadata")
                .granularity(TimeSeriesGranularity.SECONDS);

        var collectionOptions = new CreateCollectionOptions()
                .timeSeriesOptions(timeSeriesOptions)
                .expireAfter(30L, TimeUnit.DAYS);

        database.createCollection(SENSOR_READINGS, collectionOptions);
    }

    private boolean collectionExists(String collectionName) {
        return StreamSupport.stream(database.listCollectionNames().spliterator(), false)
                .anyMatch(collectionName::equals);
    }
}
