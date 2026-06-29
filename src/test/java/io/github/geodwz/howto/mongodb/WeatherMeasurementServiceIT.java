package io.github.geodwz.howto.mongodb;

import io.github.geodwz.howto.mongodb.timeseries.model.SensorMetadata;
import io.github.geodwz.howto.mongodb.timeseries.model.WeatherMeasurement;
import io.github.geodwz.howto.mongodb.timeseries.service.WeatherMeasurementService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class WeatherMeasurementServiceIT {
    @Autowired
    private WeatherMeasurementService service;

    @Test
    void write_insertOne() {
        WeatherMeasurement measurement = new WeatherMeasurement(
                Instant.now(),
                new SensorMetadata("sensor-001", "warehouse-a", "weather"),
                22.8,
                61.4,
                1012.9);
        service.write(measurement);
    }

    @Test
    void write_insertMany() {
        // create one day point of WeatherMeasurement forecast for tomorrow in granularity quarter-hour
        List<WeatherMeasurement> measurements =
                generateMeasurementsForOneDay(Instant.parse("2026-01-01T00:00:00Z"), 15);
        service.write(measurements);
    }

    private List<WeatherMeasurement> generateMeasurementsForOneDay(Instant start, int intervalMinutes) {
        if (intervalMinutes <= 0) {
            throw new IllegalArgumentException("intervalMinutes must be positive");
        }

        int minutesPerDay = 24 * 60;
        if (minutesPerDay % intervalMinutes != 0) {
            throw new IllegalArgumentException("intervalMinutes must divide one day exactly");
        }

        int measurementCount = minutesPerDay / intervalMinutes;
        SensorMetadata metadata = new SensorMetadata("sensor-001", "warehouse-a", "weather");
        List<WeatherMeasurement> measurements = new ArrayList<>(measurementCount);

        for (int index = 0; index < measurementCount; index++) {
            double dayProgress = (double) index / measurementCount;
            double dailyCycle = Math.sin(2 * Math.PI * (dayProgress - 0.25));

            measurements.add(new WeatherMeasurement(
                    start.plusSeconds((long) index * intervalMinutes * 60),
                    metadata,
                    12.0 + 8.0 * dailyCycle,
                    65.0 - 15.0 * dailyCycle,
                    1013.0 + 4.0 * Math.cos(2 * Math.PI * dayProgress)));
        }

        return measurements;
    }
}
