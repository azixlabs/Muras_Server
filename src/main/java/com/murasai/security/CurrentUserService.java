package com.murasai.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {

    public SessionUser requireUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof SessionUser user)) {
            throw new IllegalStateException("Not authenticated");
        }
        return user;
    }

    public Long requireUserId() {
        return requireUser().id();
    }
}
