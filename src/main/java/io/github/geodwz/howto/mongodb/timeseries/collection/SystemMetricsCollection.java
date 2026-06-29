package io.github.geodwz.howto.mongodb.timeseries.collection;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import com.mongodb.client.model.TimeSeriesGranularity;
import com.mongodb.client.model.TimeSeriesOptions;

public final class SystemMetricsCollection {

    private SystemMetricsCollection() {
    }

    public static void create(MongoDatabase database) {
        var options = new CreateCollectionOptions()
                .timeSeriesOptions(
                        new TimeSeriesOptions("timestamp")
                                .metaField("host")
                                .granularity(TimeSeriesGranularity.MINUTES)
                );

        database.createCollection("system_metrics", options);
    }
}
