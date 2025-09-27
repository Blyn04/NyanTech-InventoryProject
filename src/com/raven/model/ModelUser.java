package com.raven.model;

import javax.swing.Icon;
import javax.swing.ImageIcon;

public class ModelUser {

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Icon getProfile() {
        return profile;
    }

    public void setProfile(Icon profile) {
        this.profile = profile;
    }

    public ModelUser(String userName, Icon profile) {
        this.userName = userName;
        this.profile = profile;
    }

    public ModelUser() {
    }

    public Icon toIcon() {
        return new ImageIcon(getClass().getResource("/com/raven/icon/" + profile + ".png"));
    }
    
    private String userName;
    private Icon profile;
}
