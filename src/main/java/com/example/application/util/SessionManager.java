package com.example.application.util;

import com.vaadin.flow.server.VaadinSession;
import com.vaadin.flow.server.WrappedSession;
import org.springframework.stereotype.Component;
import jakarta.servlet.http.HttpSession;

@Component
public class SessionManager {
    
    public static Long getCurrentUserId() {
        // Try Vaadin session first
        VaadinSession vaadinSession = VaadinSession.getCurrent();
        if (vaadinSession != null) {
            WrappedSession session = vaadinSession.getSession();
            if (session != null) {
                Object userId = session.getAttribute("userId");
                if (userId instanceof Long) {
                    return (Long) userId;
                }
            }
        }
        return null;
    }
    
    public static void setCurrentUserId(HttpSession session, Long userId) {
        session.setAttribute("userId", userId);
        
        // Also set in Vaadin session if available
        VaadinSession vaadinSession = VaadinSession.getCurrent();
        if (vaadinSession != null) {
            vaadinSession.setAttribute("userId", userId);
        }
    }
    
    public static boolean isAuthenticated() {
        return getCurrentUserId() != null;
    }
}