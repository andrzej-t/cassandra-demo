package org.atyrpa.cassandrademo.controller;

import org.atyrpa.cassandrademo.domain.ActivityLog;
import org.atyrpa.cassandrademo.domain.ActivityType;
import org.atyrpa.cassandrademo.service.ActivityLogService;
import org.atyrpa.cassandrademo.service.SessionService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class SecuredPageController {

    private final ActivityLogService activityLogService;
    private final SessionService sessionService;

    public SecuredPageController(ActivityLogService activityLogService, SessionService sessionService) {
        this.activityLogService = activityLogService;
        this.sessionService = sessionService;
    }

    @GetMapping("/secured")
    public String showSecurePage() {
        activityLogService.saveActivityLog(new ActivityLog(sessionService.getUsername(), ActivityType.VIEW_SECURED_PAGE));

        return "redirect:/secured.html";
    }
}
