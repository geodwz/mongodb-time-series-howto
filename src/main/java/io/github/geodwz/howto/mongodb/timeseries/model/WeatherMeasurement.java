package io.github.geodwz.howto.mongodb.timeseries.model;

import java.time.Instant;

public record WeatherMeasurement(
        Instant timestamp,
        SensorMetadata metadata,
        double temperature,
        double humidity,
        double pressure) {
}