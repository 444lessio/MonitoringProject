package com.beanhub.monitoring.repository;

import com.beanhub.monitoring.model.SensorData;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless // MAGIA 1: Questa annotazione dice a WildFly: "Gestisci tu le transazioni (apri/chiudi connessione)"
public class SensorDataRepository {

    @PersistenceContext // MAGIA 2: Inietta il gestore del database pronto all'uso
    private EntityManager em;

    // Metodo per salvare un dato nel DB
    public void save(SensorData data) {
        em.persist(data);
    }

    // Metodo per cercare un dato per ID
    public SensorData findById(Long id) {
        return em.find(SensorData.class, id);
    }

    // Metodo per leggere TUTTI i dati (usiamo un linguaggio simile a SQL chiamato JPQL)
    public List<SensorData> findAll() {
        return em.createQuery("SELECT s FROM SensorData s", SensorData.class)
                 .getResultList();
    }
}