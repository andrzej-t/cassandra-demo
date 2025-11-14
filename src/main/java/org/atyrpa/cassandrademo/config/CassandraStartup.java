package org.atyrpa.cassandrademo.config;

import com.datastax.oss.driver.api.core.CqlSession;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class CassandraStartup {

    private final CqlSession cqlSession;
    private final CassandraCustomProperties cassandraCustomProperties;

    @Autowired
    public CassandraStartup(CqlSession cqlSession, CassandraCustomProperties cassandraCustomProperties) {
        this.cqlSession = cqlSession;
        this.cassandraCustomProperties = cassandraCustomProperties;
    }

    @PostConstruct
    public void init() {
        System.out.println("Starting Cassandra demo...");
        System.out.println("Cassandra TTL Seconds: " + cassandraCustomProperties.getTtlSeconds());
        System.out.println("Cassandra Compaction Window Unit: " + cassandraCustomProperties.getCompactionWindowUnit());
        System.out.println("Cassandra Compaction Window Size: " + cassandraCustomProperties.getCompactionWindowSize());
    }

    @PostConstruct
    public void wormUp() throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            try {
                cqlSession.execute("SELECT release_version FROM system.local");
                System.out.println("Connected to Cassandra");
                break;
            } catch (Exception e) {
                System.out.println("Waiting for Cassandra to connect...");
                Thread.sleep(3000);
            }
        }
    }
}
