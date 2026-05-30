package com.smartshop.agent;

import com.smartshop.model.Product;
import com.smartshop.model.UserProfile;

public class BudgetGuardian {
    public String analyze(UserProfile user, Product product, int quantity) {
        double totalCost = product.getPrice() * quantity;
        if (totalCost > user.getRemainingBudget()) {
            return String.format("❌ OVER BUDGET! $%.2f exceeds remaining $%.2f.", totalCost, user.getRemainingBudget());
        } else if (totalCost > user.getRemainingBudget() * 0.5) {
            return String.format("⚠️ This uses %.0f%% of your weekly budget. You'll have $%.2f left.",
                (totalCost / user.getWeeklyBudget()) * 100, user.getRemainingBudget() - totalCost);
        } else {
            return String.format("✅ Budget approved! $%.2f fits your plan.", totalCost);
        }
    }
    
    public boolean canAfford(UserProfile user, Product product, int quantity) {
        return (product.getPrice() * quantity) <= user.getRemainingBudget();
    }
}