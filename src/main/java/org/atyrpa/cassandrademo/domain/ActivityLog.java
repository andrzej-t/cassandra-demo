package org.atyrpa.cassandrademo.domain;

import org.springframework.data.annotation.PersistenceCreator;
import org.springframework.data.cassandra.core.cql.Ordering;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.CassandraType;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;
import org.springframework.data.cassandra.core.mapping.Table;

import java.io.Serializable;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;


@Table("activity_logs_tbl")
public class ActivityLog implements Serializable {

    @CassandraType(type = CassandraType.Name.UUID)
    @PrimaryKeyColumn(name = "id", ordinal = 2, type = PrimaryKeyType.CLUSTERED, ordering = Ordering.ASCENDING)
    private UUID id;
    @PrimaryKeyColumn(name = "user_id", ordinal = 0, type = PrimaryKeyType.PARTITIONED, ordering = Ordering.DESCENDING)
    private String userId;
    @PrimaryKeyColumn(name = "created_at", ordinal = 1, type = PrimaryKeyType.CLUSTERED, ordering = Ordering.ASCENDING)
    private String createdAt;
    @Column("activity_type")
    private ActivityType activityType;

    @PersistenceCreator
    public ActivityLog(String userId, ActivityType activityType) {
        this.userId = Objects.equals(userId, null) ? "unknown" : userId;
        this.createdAt = DateTimeFormatter.ISO_INSTANT.format(Instant.now());
        this.id = UUID.randomUUID();
        this.activityType = activityType;
    }

    public UUID getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public void setActivityType(ActivityType activityType) {
        this.activityType = activityType;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "id: " + id + '\'' +
                "userId: " + userId + '\'' +
                "activityType: " + activityType + '\'' +
                "createdAt: " + createdAt;
    }
}
