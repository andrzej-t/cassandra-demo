package org.atyrpa.cassandrademo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;


@Component
@ConfigurationProperties(prefix = "cassandra-demo")
public class CassandraCustomProperties {

    private int ttlSeconds;
    private String compactionWindowUnit;
    private int compactionWindowSize;

    public int getTtlSeconds() {
        return ttlSeconds;
    }

    public void setTtlSeconds(int ttlSeconds) {
        this.ttlSeconds = ttlSeconds;
    }

    public String getCompactionWindowUnit() {
        return compactionWindowUnit;
    }

    public void setCompactionWindowUnit(String compactionWindowUnit) {
        this.compactionWindowUnit = compactionWindowUnit;
    }

    public int getCompactionWindowSize() {
        return compactionWindowSize;
    }

    public void setCompactionWindowSize(int compactionWindowSize) {
        this.compactionWindowSize = compactionWindowSize;
    }
}
