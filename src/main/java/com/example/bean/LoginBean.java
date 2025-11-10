package com.example.bean;

import javax.enterprise.context.SessionScoped;
import javax.inject.Named;
import java.io.Serializable;

@Named
@SessionScoped
public class LoginBean implements Serializable {
    private String username;
    private String password;
    private boolean loggedIn = false;

    public String login() {
        // Simple stubbed login for demo: require username and password non-empty
        if (username != null && !username.isEmpty() && password != null && !password.isEmpty()) {
            loggedIn = true;
            return "dashboard.xhtml?faces-redirect=true";
        }
        return null;
    }

    public String logout() {
        loggedIn = false;
        username = null;
        return "login.xhtml?faces-redirect=true";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }
}
