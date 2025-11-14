package org.atyrpa.cassandrademo.repository;

import org.atyrpa.cassandrademo.domain.ActivityLog;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.cassandra.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ActivityLogRepository extends CassandraRepository<ActivityLog, Long> {


    List<ActivityLog> findAllByUserId(String userId);

    @Query("SELECT * FROM my_keyspace.activity_logs_tbl WHERE user_id = :userId ORDER BY created_at DESC LIMIT :limit;")
    List<ActivityLog> findRecentByUserId(String userId, Integer limit);

    @Query("SELECT * FROM my_keyspace.activity_logs_tbl WHERE user_id = :userId AND created_at > :start AND created_at < :end ORDER BY created_at ASC;")
    List<ActivityLog> findByUserIdAndTimeFrame(String userId, String start, String end);
}
