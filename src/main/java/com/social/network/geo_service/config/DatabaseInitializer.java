package com.social.network.geo_service.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Component;

@Component
public class DatabaseInitializer {

    private final DatabaseClient databaseClient;

    public DatabaseInitializer(DatabaseClient databaseClient) {
        this.databaseClient = databaseClient;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void initializeDatabase() {
        databaseClient.sql("""
            CREATE TABLE IF NOT EXISTS cities (
                id UUID PRIMARY KEY,
                title VARCHAR(255),
                is_deleted BOOLEAN,
                country_id UUID
            );
        """).then().subscribe();
    }
}