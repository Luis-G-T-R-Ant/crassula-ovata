package com.jade.model;

public class Lesson {
    private int id;
    private String title;
    private String icon;
    private String color;
    private int xp;
    private int order;
    
    // Constructors, Getters and Setters
    public Lesson() {}
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }
    
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    
    public int getXp() { return xp; }
    public void setXp(int xp) { this.xp = xp; }
    
    public int getOrder() { return order; }
    public void setOrder(int order) { this.order = order; }
}