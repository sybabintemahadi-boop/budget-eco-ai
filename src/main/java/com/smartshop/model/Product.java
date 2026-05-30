package com.smartshop.model;

public class Product {
    private String name;
    private double price;
    private String category;
    private int daysUntilExpiration;
    private double carbonFootprint;
    private boolean isLocal;
    
    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.daysUntilExpiration = 7;
        this.carbonFootprint = 1.0;
        this.isLocal = true;
    }
    
    // Getters
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public int getDaysUntilExpiration() { return daysUntilExpiration; }
    public double getCarbonFootprint() { return carbonFootprint; }
    public boolean isLocal() { return isLocal; }
    
    // Setters for eco data
    public void setDaysUntilExpiration(int days) { this.daysUntilExpiration = days; }
    public void setCarbonFootprint(double co2) { this.carbonFootprint = co2; }
    public void setLocal(boolean local) { this.isLocal = local; }
}