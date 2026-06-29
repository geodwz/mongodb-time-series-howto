package io.github.geodwz.howto.mongodb.timeseries.collection;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import com.mongodb.client.model.TimeSeriesOptions;

import java.util.concurrent.TimeUnit;

public final class FourHourWeatherCollection {

    private static final long FOUR_HOURS_IN_SECONDS = 14_400L;

    private FourHourWeatherCollection() {
    }

    public static void create(MongoDatabase database) {
        var options = new CreateCollectionOptions()
                .timeSeriesOptions(
                        new TimeSeriesOptions("timestamp")
                                .metaField("metadata")
                                .bucketMaxSpan(FOUR_HOURS_IN_SECONDS, TimeUnit.SECONDS)
                                .bucketRounding(FOUR_HOURS_IN_SECONDS, TimeUnit.SECONDS)
                );

        database.createCollection("weather_4h", options);
    }
}
