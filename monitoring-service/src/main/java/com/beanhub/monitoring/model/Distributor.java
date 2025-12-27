package com.beanhub.monitoring.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "distributor")
public class Distributor implements Serializable {

    @Id
    // RIMOSSO @GeneratedValue: l'ID viene deciso dal Gestore (es. "D-01") [cite: 63]
    private String id; 

    // Rappresenta la posizione nell'università (es. "Library", "Caffetteria") [cite: 8, 56]
    @Column(nullable = false)
    private String location; 

    // Stati richiesti: ACTIVE, MAINTENANCE, BROKEN [cite: 8, 12]
    @Column(nullable = false)
    private String status; 

    private Double latitude;
    private Double longitude;

    // Per la logica del controllo guasti ogni 3 minuti [cite: 12, 22]
    @Column(name = "last_heartbeat")
    private LocalDateTime lastHeartbeat;

    public Distributor() {}

    // Costruttore aggiornato per includere ID e Location
    public Distributor(String id, String location, String status, Double latitude, Double longitude) {
        this.id = id;
        this.location = location;
        this.status = status;
        this.latitude = latitude;
        this.longitude = longitude;
        this.lastHeartbeat = LocalDateTime.now();
    }

    // --- GETTERS & SETTERS ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public LocalDateTime getLastHeartbeat() { return lastHeartbeat; }
    public void setLastHeartbeat(LocalDateTime lastHeartbeat) { this.lastHeartbeat = lastHeartbeat; }
}