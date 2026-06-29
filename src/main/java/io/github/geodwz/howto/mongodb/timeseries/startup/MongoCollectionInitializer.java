package io.github.geodwz.howto.mongodb.timeseries.startup;


import io.github.geodwz.howto.mongodb.timeseries.collection.TimeSeriesCollectionService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MongoCollectionInitializer implements ApplicationRunner {

    private final TimeSeriesCollectionService collectionService;

    public MongoCollectionInitializer(TimeSeriesCollectionService collectionService) {
        this.collectionService = collectionService;
    }

    @Override
    public void run(ApplicationArguments args) {
        collectionService.createSensorReadingsCollectionIfMissing();
    }
}