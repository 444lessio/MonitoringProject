package com.beanhub.monitoring.config;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;

@Singleton
@Startup
public class DatabaseSetup {

    @Resource(lookup = "java:comp/DefaultDataSource")
    private DataSource dataSource;

    @PostConstruct
    public void init() {
        System.out.println("--------------------------------------------------");
        System.out.println("⚙️  DATABASE SETUP: Inizializzazione dati di prova...");
        
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {

            // NOTA: La tabella viene già creata da Hibernate grazie a persistence.xml
            // Qui ci limitiamo a inserire dati coerenti con il nuovo modello (String ID e Location)

            // Puliamo i dati per evitare errori di chiave duplicata al riavvio
            statement.execute("DELETE FROM distributor"); 


        } catch (Exception e) {
            System.err.println("❌ ERRORE SETUP DB: " + e.getMessage());
            // Non blocchiamo l'avvio del server se i dati di prova falliscono
        }
        System.out.println("--------------------------------------------------");
    }
}