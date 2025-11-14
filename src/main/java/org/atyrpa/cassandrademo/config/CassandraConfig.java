package org.atyrpa.cassandrademo.config;

import com.datastax.oss.driver.api.core.CqlSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.InetSocketAddress;


@Configuration
@EnableConfigurationProperties(DataStaxDriverProperties.class)
public class CassandraConfig {

    @Value("${spring.cassandra.contact-points}")
    private String contactPoints;

    @Value("${spring.cassandra.port}")
    private int port;

    @Value("${spring.cassandra.keyspace-name}")
    private String keyspaceName;

    @Value("${spring.cassandra.username}")
    private String username;

    @Value("${spring.cassandra.password}")
    private String password;

    @Value("${spring.cassandra.local-datacenter}")
    private String localDatacenter;

    @Bean
    public CqlSession cqlSession() {
        try (CqlSession tempSession = CqlSession.builder()
                .addContactPoint(new InetSocketAddress(contactPoints, port))
                .withLocalDatacenter(localDatacenter)
                .withAuthCredentials(username, password)
                .build()) {
            System.out.println("Attempting to create keyspace '" + keyspaceName + "' if it does not exist.");
            tempSession.execute(
                    "CREATE KEYSPACE IF NOT EXISTS " + keyspaceName +
                            " WITH replication = {'class':'SimpleStrategy', 'replication_factor':1};"
            );
            System.out.println("Keyspace '" + keyspaceName + "' ensured to exist.");
        } catch (Exception e) {
            System.err.println("Warning: Could not perform initial keyspace creation for '" + keyspaceName + "'. " +
                    "It might already exist or Cassandra is not fully ready: " + e.getMessage());
        }

        return CqlSession.builder()
                .addContactPoint(new InetSocketAddress(contactPoints, port))
                .withLocalDatacenter(localDatacenter)
                .withAuthCredentials(username, password)
                .withKeyspace(keyspaceName)
                .build();
    }
}
