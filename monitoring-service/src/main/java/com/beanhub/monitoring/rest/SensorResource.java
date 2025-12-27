package com.beanhub.monitoring.rest;

import com.beanhub.monitoring.model.SensorData;
import com.beanhub.monitoring.repository.SensorDataRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/sensors") // L'indirizzo web sarà .../sensors
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorResource {

    @Inject // Collega automaticamente il Repository che abbiamo appena creato
    private SensorDataRepository repository;

    // GET: Legge tutti i dati
    // Si usa andando su: http://localhost:8080/monitoring-service/api/sensors
    @GET
    public List<SensorData> getAllSensors() {
        return repository.findAll();
    }

    // POST: Crea un dato di prova (utile per testare subito)
    // Si usa andando su: http://localhost:8080/monitoring-service/api/sensors/test
    @GET // Uso GET per comodità tua, così puoi testarlo dal browser senza strumenti strani
    @Path("/test")
    public String createTestData() {
        SensorData d1 = new SensorData("CPU_TEMP", 65.0, "Celsius");
        SensorData d2 = new SensorData("RAM_USAGE", 4096.0, "MB");
        
        repository.save(d1);
        repository.save(d2);
        
        return "Dati di prova inseriti! Aggiorna la pagina /api/sensors per vederli.";
    }
}