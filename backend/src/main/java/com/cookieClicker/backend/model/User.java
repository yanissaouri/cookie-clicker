package com.cookieClicker.backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;


@Table("users")
public class User {
    @Id
    private long id;
    private String pseudo;
    private long cookieCount;
    private long cookieMax;
    private int autoClickUpgradeLevel;
    private int  clickMultiplierUpgradeLevel;


    //getters
    public long getId() {
        return id;
    }

    public String getPseudo() {
        return pseudo;
    }

    public long getCookieCount() {
        return cookieCount;
    }

    public long getCookieMax() {
        return cookieMax;
    }

    public int getAutoClickUpgradeLevel() {
        return autoClickUpgradeLevel;
    }

    public int getClickMultiplierUpgradeLevel() {
        return clickMultiplierUpgradeLevel;
    }

    //setters
    public void setId(long id) {
        this.id = id;
    }

    public void setPseudo(String pseudo) {
        this.pseudo = pseudo;
    }

    public void setCookieCount(long cookieCount) {
        this.cookieCount = cookieCount;
    }

    public void setCookieMax(long cookieMax) {
        this.cookieMax = cookieMax;
    }

    public void setAutoClickUpgradeLevel(int autoClickUpgradeLevel) {
        this.autoClickUpgradeLevel = autoClickUpgradeLevel;
    }

    public void setClickMultiplierUpgradeLevel(int clickMultiplierUpgradeLevel) {
        this.clickMultiplierUpgradeLevel = clickMultiplierUpgradeLevel;
    }
}
