package com.ngcin.rune.common.utils;

import com.ngcin.rune.common.security.SecurityUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class UserContext {

    private static final ThreadLocal<SecurityUser> CURRENT_USER = new ThreadLocal<>();

    public static void set(SecurityUser user) {
        CURRENT_USER.set(user);
    }

    public static SecurityUser get() {
        return CURRENT_USER.get();
    }

    public static Long getId() {
        SecurityUser user = get();
        return user != null ? user.id() : null;
    }

    public static String getUsername() {
        SecurityUser user = get();
        return user != null ? user.username() : null;
    }

    public static void clear() {
        CURRENT_USER.remove();
    }

    public static boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.isAuthenticated();
    }
}
