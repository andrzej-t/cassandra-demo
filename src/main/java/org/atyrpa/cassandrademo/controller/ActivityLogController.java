package org.atyrpa.cassandrademo.controller;

import org.atyrpa.cassandrademo.domain.ActivityLog;
import org.atyrpa.cassandrademo.domain.ImportCsvDto;
import org.atyrpa.cassandrademo.service.ActivityLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;


@RestController
@RequestMapping("/logs")
public class ActivityLogController {

    private final ActivityLogService activityLogService;

    @Autowired
    public ActivityLogController(ActivityLogService activityLogService) {
        this.activityLogService = activityLogService;
    }

    @GetMapping(path = "/{userId}")
    public ResponseEntity<List<ActivityLog>> findActivityLogsByUserId(@PathVariable String userId) {

        return ResponseEntity.ok(activityLogService.findActivityLogsByUserId(userId));
    }

    @GetMapping(path = "/{userId}/{limit}")
    public ResponseEntity<List<ActivityLog>> findRecentActivityLogsByUserId(@PathVariable String userId, @PathVariable int limit) {

        return ResponseEntity.ok(activityLogService.findRecentActivityLogsByUserId(userId, limit));
    }

    @GetMapping(path = "/{userId}/{start}/{end}")
    public ResponseEntity<List<ActivityLog>> findByUserIdAndTimeFrame(@PathVariable String userId, @PathVariable String start, @PathVariable String end) {

        return ResponseEntity.ok(activityLogService.findByUserIdAndTimeFrame(userId, start, end));
    }

    @PostMapping(path = "/import")
    public ResponseEntity<String> insertActivityLogsFromCSV(@RequestBody ImportCsvDto importCsvDto) throws IOException {
        activityLogService.insertActivityLogsFromCSV(importCsvDto.getPathToFile());

        return ResponseEntity.ok().build();
    }
}
