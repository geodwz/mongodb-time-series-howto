package io.github.geodwz.howto.mongodb.timeseries.model;

public record SensorMetadata(
        String deviceId,
        String location,
        String sensorType) {
}