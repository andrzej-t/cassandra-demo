package org.atyrpa.cassandrademo.service;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.SimpleStatement;
import org.atyrpa.cassandrademo.domain.ActivityLog;
import org.atyrpa.cassandrademo.repository.ActivityLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.UUID;


@Service
public class ActivityLogService {

    private final ActivityLogRepository activityLogRepository;
    private final CqlSession cqlSession;

    @Autowired
    public ActivityLogService(ActivityLogRepository activityLogRepository, CqlSession cqlSession) {
        this.activityLogRepository = activityLogRepository;
        this.cqlSession = cqlSession;
    }

    public void saveActivityLog(ActivityLog activityLog) {
        activityLogRepository.save(activityLog);
    }

    public List<ActivityLog> findActivityLogsByUserId(String userId) {

        return activityLogRepository.findAllByUserId(userId);
    }

    public List<ActivityLog> findRecentActivityLogsByUserId(String userId, Integer limit) {

        return activityLogRepository.findRecentByUserId(userId, limit);
    }

    public List<ActivityLog> findByUserIdAndTimeFrame(String userId, String start, String end) {

        return activityLogRepository.findByUserIdAndTimeFrame(userId, start, end);
    }

    public void insertActivityLogsFromCSV(String filePath) throws IOException {

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            reader.readLine();

            int recordsImported = 0;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");

                if (parts.length != 4) {
                    System.err.println("Skipping malformed CSV line (expected 4 parts): " + line);
                    continue;
                }

                try {
                    String userId = parts[0].trim();
                    String createdAtStr = parts[1].trim();
                    String idStr = parts[2].trim();
                    String activityType = parts[3].trim();

                    UUID id = UUID.fromString(idStr);
                    String formattedCreatedAt;
                    try {
                        formattedCreatedAt = DateTimeFormatter.ISO_INSTANT.format(Instant.parse(createdAtStr));
                    } catch (DateTimeParseException e) {
                        System.err.println("Could not parse timestamp '" + createdAtStr + "' from CSV. Using current time for record: " + line + " Error: " + e.getMessage());
                        formattedCreatedAt = DateTimeFormatter.ISO_INSTANT.format(Instant.now());
                    }

                    cqlSession.execute(
                            SimpleStatement.builder(
                                            "INSERT INTO my_keyspace.activity_logs_tbl (id, user_id, created_at, activity_type) VALUES (?, ?, ?, ?)"
                                    )
                                    .addPositionalValues(id, userId, formattedCreatedAt, activityType)
                                    .build()
                    );
                    recordsImported++;
                } catch (IllegalArgumentException e) {
                    System.err.println("Error parsing data (e.g., UUID format) from CSV line: " + line + ". Error: " + e.getMessage());
                } catch (Exception e) {
                    System.err.println("Error inserting data into Cassandra for line: " + line + ". Error: " + e.getMessage());
                }
            }
            System.out.println("Successfully imported " + recordsImported + " records from " + filePath);

        } catch (IOException e) {
            System.err.println("Failed to read CSV file from path: " + filePath + ". Please ensure the file exists and is accessible. Error: " + e.getMessage());
            throw e;
        }
    }
}
