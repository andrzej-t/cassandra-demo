package org.atyrpa.cassandrademo.service;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;

import java.util.Objects;


@Service
public class SessionService {

    public String getSessionId() {
        return Objects.requireNonNull(RequestContextHolder.getRequestAttributes()).getSessionId();
    }

    public String getUsername() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
