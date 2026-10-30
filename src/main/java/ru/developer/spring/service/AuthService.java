package ru.developer.spring.service;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import ru.developer.spring.model.User;

@Service
public final class AuthService {

    private static final String USER_ATTRIBUTE_NAME = "authUser";


    public User getCurrentUser(HttpSession session) {
        if (session == null) {
            return null;
        }
        Object object = session.getAttribute(USER_ATTRIBUTE_NAME);
        return (object instanceof User user) ? user : null;
    }

    public boolean isAuthorized(HttpSession session) {
        return getCurrentUser(session) != null;
    }

    public void authorize(HttpSession session, User user) {
        if (session == null) {
            throw new IllegalStateException("Нет HTTP-сессии — нельзя авторизовать пользователя");
        }
        session.setAttribute(USER_ATTRIBUTE_NAME, user);
    }

    public void logout(HttpSession session) {
        if (session != null) {
            session.invalidate();
        }
    }

    public boolean isAdmin(HttpSession session) {
        User user = getCurrentUser(session);
        return user != null && "ADMIN".equals(user.getRole());
    }
}



