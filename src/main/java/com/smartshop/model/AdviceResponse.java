package com.smartshop.model;

public class AdviceResponse {
    private boolean approved;
    private String budgetMessage;
    private String ecoMessage;
    private double newBudget;
    private int ecoPointsEarned;
    
    public AdviceResponse(boolean approved, String budgetMessage, String ecoMessage,
                          double newBudget, int ecoPointsEarned) {
        this.approved = approved;
        this.budgetMessage = budgetMessage;
        this.ecoMessage = ecoMessage;
        this.newBudget = newBudget;
        this.ecoPointsEarned = ecoPointsEarned;
    }
    
    public boolean isApproved() { return approved; }
    public String getBudgetMessage() { return budgetMessage; }
    public String getEcoMessage() { return ecoMessage; }
    public double getNewBudget() { return newBudget; }
    public int getEcoPointsEarned() { return ecoPointsEarned; }
}