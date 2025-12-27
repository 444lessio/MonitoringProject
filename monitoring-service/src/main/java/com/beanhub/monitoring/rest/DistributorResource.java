package com.beanhub.monitoring.rest;

import com.beanhub.monitoring.model.Distributor;
import com.beanhub.monitoring.repository.DistributorRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Path("/distributors")
@Produces(MediaType.APPLICATION_JSON)

public class DistributorResource {

    @Inject
    private DistributorRepository repository;

    // --- 1. Endpoint per la MAPPA (GET) ---
    @GET
    public List<Distributor> getAllDistributors() {
        List<Distributor> list = repository.findAll();
        LocalDateTime now = LocalDateTime.now();

        for (Distributor d : list) {
            // REQUISITO PDF: Marcare come guasto se non riceve heartbeat per 3 minuti
            // Se è in manutenzione, l'assignment dice di non segnarlo come guasto 
            if ("MAINTENANCE".equalsIgnoreCase(d.getStatus())) {
                continue;
            }

            long minutesElapsed = ChronoUnit.MINUTES.between(d.getLastHeartbeat(), now);

            if (minutesElapsed > 3) {
                if (!"BROKEN".equalsIgnoreCase(d.getStatus())) {
                    d.setStatus("BROKEN");
                    repository.save(d);
                }
            } 
        }
        return list;
    }

    // --- 2. Endpoint per l'HEARTBEAT (POST) ---
    // Cambiato PathParam in String per accettare "D-01" [cite: 11]
    @POST
    @Path("/{id}/heartbeat")
    public Response receiveHeartbeat(@PathParam("id") String id) {
        Distributor d = repository.findById(id);
        
        if (d == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Distributore non trovato").build();
        }

        d.setLastHeartbeat(LocalDateTime.now());
        
        // Se riceve heartbeat, il distributore è attivo [cite: 22]
        if ("BROKEN".equalsIgnoreCase(d.getStatus())) {
            d.setStatus("ACTIVE");
        }

        repository.save(d);
        return Response.ok("Heartbeat ricevuto per " + id).build();
    }

    // --- 3. Endpoint per SINCRONIZZAZIONE (POST) ---
    // Usato dal "Gestore del sistema" su Spring Boot [cite: 10, 63]
   // In DistributorResource.java (Monitoring Service)

@POST
@Consumes(MediaType.APPLICATION_JSON)
public Response addDistributor(Distributor d) {
    // --- STAMPE DI DEBUG (Le "Spie") ---
    System.out.println("------------------------------------------------");
    System.out.println("📥 RICHIESTA RICEVUTA DA MANAGER");
    System.out.println("🆔 ID: " + d.getId());
    System.out.println("👀 Stato ricevuto nel JSON: " + d.getStatus());

    // Se lo stato arriva NULL, qui scatta il problema
    if (d.getStatus() == null) {
        System.out.println("⚠️ ATTENZIONE: Lo stato è NULL! Forzo ACTIVE.");
        d.setStatus("ACTIVE");
    } else {
        System.out.println("✅ Uso lo stato ricevuto: " + d.getStatus());
    }

    if (d.getLastHeartbeat() == null) {
        d.setLastHeartbeat(LocalDateTime.now());
    }
    
    repository.save(d);
    System.out.println("💾 Salvato nel DB Monitoring.");
    System.out.println("------------------------------------------------");

    return Response.ok(d).build();
}
    
    // --- 4. Endpoint per STATO (PUT) ---
    // Per addetto manutenzione o gestore [cite: 10, 44, 49]
    @PUT
    @Path("/{id}/status")
    public Response updateStatus(@PathParam("id") String id, @QueryParam("newStatus") String newStatus) {
        Distributor d = repository.findById(id);
        if (d == null) return Response.status(Response.Status.NOT_FOUND).build();
        
        d.setStatus(newStatus.toUpperCase()); 
        repository.save(d);
        
        return Response.ok(d).build();
    }

// --- 5. Endpoint per RIMOZIONE (DELETE) ---
    @DELETE
    @Path("/{id}")
    public Response deleteDistributor(@PathParam("id") String id) {
        try {
            // CAMBIATO: usa 'repository' (l'istanza iniettata), non 'DistributorRepository'
            repository.deleteById(id); 
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                           .entity("Distributore non trovato..." + id)
                           .build();
        }
    }
}