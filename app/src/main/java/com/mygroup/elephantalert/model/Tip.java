package com.mygroup.elephantalert.model;

public class Tip {
    public String title;
    public String description;
    public String icon; // Using emoji for simplicity

    public Tip(String title, String description, String icon) {
        this.title = title;
        this.description = description;
        this.icon = icon;
    }
}