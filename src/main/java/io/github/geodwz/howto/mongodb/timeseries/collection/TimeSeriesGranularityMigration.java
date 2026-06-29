package io.github.geodwz.howto.mongodb.timeseries.collection;

import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public final class TimeSeriesGranularityMigration {

    private TimeSeriesGranularityMigration() {
    }

    public static void changeSensorReadingsToMinutes(MongoDatabase database) {
        var command = new Document("collMod", "sensor_readings")
                .append("timeseries", new Document("granularity", "minutes"));

        database.runCommand(command);
    }
}