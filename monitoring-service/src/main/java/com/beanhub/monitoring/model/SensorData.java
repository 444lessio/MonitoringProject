package com.beanhub.monitoring.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import jakarta.persistence.Column;

@Entity
@Table(name = "sensor_data")
public class SensorData implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "metric_name", nullable = false)
    private String metricName; // Es: "CPU_LOAD", "MEMORY_USAGE"

    @Column(name = "sensor_value")
    private Double value;      // Es: 45.5

    @Column(nullable = false)
    private String unit;       // Es: "%", "MB", "Celsius"

    private LocalDateTime timestamp;

    // Costruttore vuoto (obbligatorio per JPA)
    public SensorData() {
    }

    // Costruttore utile per noi
    public SensorData(String metricName, Double value, String unit) {
        this.metricName = metricName;
        this.value = value;
        this.unit = unit;
        this.timestamp = LocalDateTime.now();
    }

    // --- GETTERS & SETTERS (Fondamentali!) ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMetricName() { return metricName; }
    public void setMetricName(String metricName) { this.metricName = metricName; }

    public Double getValue() { return value; }
    public void setValue(Double value) { this.value = value; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    // toString per debug facile
    @Override
    public String toString() {
        return "SensorData{id=" + id + ", metric='" + metricName + "', value=" + value + " " + unit + "}";
    }
}