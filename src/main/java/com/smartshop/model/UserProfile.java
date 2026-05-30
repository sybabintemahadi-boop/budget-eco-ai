package com.smartshop.model;

import java.util.ArrayList;
import java.util.List;

public class UserProfile {
    private String userId;
    private double weeklyBudget;
    private double remainingBudget;
    private double totalSaved;
    private int ecoPoints;
    private List<String> badges;
    
    public UserProfile(String userId) {
        this.userId = userId;
        this.weeklyBudget = 100.0;
        this.remainingBudget = 100.0;
        this.totalSaved = 0;
        this.ecoPoints = 0;
        this.badges = new ArrayList<>();
    }
    
    public String getUserId() { return userId; }
    public double getWeeklyBudget() { return weeklyBudget; }
    public double getRemainingBudget() { return remainingBudget; }
    public double getTotalSaved() { return totalSaved; }
    public int getEcoPoints() { return ecoPoints; }
    public List<String> getBadges() { return badges; }
    
    public void deductFromBudget(double amount) { this.remainingBudget -= amount; }
    public void addSavings(double saved) { this.totalSaved += saved; }
    public void addEcoPoints(int points) { 
        this.ecoPoints += points;
        checkBadges();
    }
    
    private void checkBadges() {
        if (totalSaved >= 50 && !badges.contains("💰 Saver"))
            badges.add("💰 Saver");
        if (ecoPoints >= 100 && !badges.contains("🌿 Eco Warrior"))
            badges.add("🌿 Eco Warrior");
    }
}