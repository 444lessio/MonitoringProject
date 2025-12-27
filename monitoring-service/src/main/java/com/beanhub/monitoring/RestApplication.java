package com.beanhub.monitoring;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

@ApplicationPath("/api") // Questo attiva il prefisso /api per tutte le tue risorse
public class RestApplication extends Application {
    // Non serve scrivere nulla qui dentro, basta che esista!
}