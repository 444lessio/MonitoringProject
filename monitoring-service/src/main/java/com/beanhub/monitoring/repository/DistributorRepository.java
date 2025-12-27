package com.beanhub.monitoring.repository;

import com.beanhub.monitoring.model.Distributor;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class DistributorRepository {

    @PersistenceContext
    private EntityManager em;

  public void save(Distributor d) {
    String cleanId = d.getId().trim();
    Distributor existing = em.find(Distributor.class, cleanId);

    if (existing != null) {
        // --- UPDATE SICURO ---
        
        // Controlliamo che l'oggetto Double non sia NULL prima di usarlo
        if (d.getLatitude() != null) { 
            existing.setLatitude(d.getLatitude());
        }
        
        if (d.getLongitude() != null) {
            existing.setLongitude(d.getLongitude());
        }

        if (d.getLocation() != null) {
            existing.setLocation(d.getLocation());
        }
        
        if (d.getStatus() != null && !d.getStatus().isEmpty()) {
            existing.setStatus(d.getStatus());
        }

        if (d.getLastHeartbeat() != null) {
            existing.setLastHeartbeat(d.getLastHeartbeat());
        }

        System.out.println("🔄 Monitoraggio: Dati aggiornati per " + cleanId);

    } else {
        // --- INSERT ---
        // Se i valori sono nulli in fase di creazione, mettiamo dei default sicuri
        if (d.getStatus() == null) d.setStatus("ACTIVE");
        if (d.getLastHeartbeat() == null) d.setLastHeartbeat(LocalDateTime.now());
        if (d.getLatitude() == null) d.setLatitude(0.0);
        if (d.getLongitude() == null) d.setLongitude(0.0);

        em.persist(d);
        System.out.println("🆕 Monitoraggio: Nuovo distributore inserito " + cleanId);
    }
}


    // Cambiato il parametro da Long a String per accettare ID come "D-01"
    public Distributor findById(String id) {
        if (id == null) return null;
        return em.find(Distributor.class, id);
    }

    public List<Distributor> findAll() {
        return em.createQuery("SELECT d FROM Distributor d", Distributor.class).getResultList();
    }
    
    // Metodo per la rimozione sincronizzata (Richiesto dal punto 10 dell'Assegnamento) 
    public void deleteById(String id) {
    Distributor d = em.find(Distributor.class, id); // em.find è più diretto di findById
    if (d != null) {
        em.remove(d);
        System.out.println("🗑️  Distributore " + id + " eliminato.");
    } else
    {
        System.out.println("⚠️  Distributore " + id + " non trovato per l'eliminazione.");
    }
}
}