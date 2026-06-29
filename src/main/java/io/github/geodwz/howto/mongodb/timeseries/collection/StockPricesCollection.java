package io.github.geodwz.howto.mongodb.timeseries.collection;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.CreateCollectionOptions;
import com.mongodb.client.model.TimeSeriesGranularity;
import com.mongodb.client.model.TimeSeriesOptions;

public final class StockPricesCollection {

    private StockPricesCollection() {
    }

    public static void create(MongoDatabase database) {
        var options = new CreateCollectionOptions()
                .timeSeriesOptions(
                        new TimeSeriesOptions("date")
                                .metaField("symbol")
                                .granularity(TimeSeriesGranularity.HOURS)
                );

        database.createCollection("stock_prices", options);
    }
}