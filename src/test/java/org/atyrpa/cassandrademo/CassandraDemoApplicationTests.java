package org.atyrpa.cassandrademo;

import com.datastax.oss.driver.api.core.CqlSession;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.CassandraContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.net.InetSocketAddress;


@SpringBootTest
@Testcontainers
class CassandraDemoApplicationTests {

    @Container
    static CassandraContainer<?> cassandraContainer = new CassandraContainer<>(DockerImageName.parse("cassandra:latest"))
            .withExposedPorts(9042)
            .withStartupAttempts(3)
            .withEnv("CASSANDRA_USERNAME", "cassandra")
            .withEnv("CASSANDRA_PASSWORD", "cassandra");

    @DynamicPropertySource
    static void registerCassandraProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.cassandra.contact-points", () -> cassandraContainer.getHost());
        registry.add("spring.cassandra.port", () -> cassandraContainer.getMappedPort(9042));
        registry.add("spring.cassandra.username", () -> "cassandra");
        registry.add("spring.cassandra.password", () -> "cassandra");
        registry.add("spring.cassandra.local-datacenter", () -> "datacenter1");
    }

    @BeforeAll
    static void setupCassandra() {
        try (CqlSession session = CqlSession.builder()
                .addContactPoint(new InetSocketAddress(cassandraContainer.getHost(), cassandraContainer.getMappedPort(9042)))
                .withLocalDatacenter("datacenter1")
                .withAuthCredentials("cassandra", "cassandra")
                .build()) {
            session.execute("CREATE KEYSPACE IF NOT EXISTS my_keyspace WITH replication = {'class':'SimpleStrategy', 'replication_factor':1};");
            session.execute("USE my_keyspace;");
            session.execute(
                    "CREATE TABLE IF NOT EXISTS activity_logs_tbl (" +
                            "id UUID," +
                            "user_id TEXT," +
                            "created_at TEXT," +
                            "activity_type TEXT," +
                            "PRIMARY KEY (user_id, created_at, id));"
            );
        }
    }

    @Test
    void contextLoads() {
    }
}
