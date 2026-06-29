package io.github.geodwz.howto.mongodb.timeseries.collection;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import com.mongodb.client.model.TimeSeriesGranularity;
import com.mongodb.client.model.TimeSeriesOptions;

public final class IotTelemetryCollection {

    private IotTelemetryCollection() {
    }

    public static void create(MongoDatabase database) {
        var options = new CreateCollectionOptions()
                .timeSeriesOptions(
                        new TimeSeriesOptions("ts")
                                .metaField("device")
                                .granularity(TimeSeriesGranularity.SECONDS)
                );

        database.createCollection("iot_telemetry", options);
    }
}