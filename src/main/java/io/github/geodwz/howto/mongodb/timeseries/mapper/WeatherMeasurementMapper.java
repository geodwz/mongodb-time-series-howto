package io.github.geodwz.howto.mongodb.timeseries.mapper;

import io.github.geodwz.howto.mongodb.timeseries.model.WeatherMeasurement;
import org.bson.Document;

public final class WeatherMeasurementMapper {

    public static Document toDocument(WeatherMeasurement measurement) {
        return new Document("timestamp", measurement.timestamp())
                .append("metadata",
                        new Document("deviceId", measurement.metadata().deviceId())
                                .append("location", measurement.metadata().location())
                                .append("sensorType", measurement.metadata().sensorType()))
                .append("temperature", measurement.temperature())
                .append("humidity", measurement.humidity())
                .append("pressure", measurement.pressure());
    }

    private WeatherMeasurementMapper() {
    }
}
