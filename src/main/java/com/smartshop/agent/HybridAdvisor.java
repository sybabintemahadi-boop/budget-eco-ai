package com.smartshop.agent;

import com.smartshop.model.AdviceResponse;
import com.smartshop.model.Product;
import com.smartshop.model.UserProfile;

public class HybridAdvisor {
    private BudgetGuardian budgetGuardian = new BudgetGuardian();
    private EcoGuardian ecoGuardian = new EcoGuardian();
    
    public AdviceResponse getAdvice(UserProfile user, Product product, int quantity) {
        String budgetMsg = budgetGuardian.analyze(user, product, quantity);
        boolean canAfford = budgetGuardian.canAfford(user, product, quantity);
        
        String[] ecoResult = ecoGuardian.analyze(product, quantity);
        String ecoMsg = ecoResult[0];
        int ecoPoints = Integer.parseInt(ecoResult[1]);
        
        if (!canAfford) {
            return new AdviceResponse(false, budgetMsg, ecoMsg, user.getRemainingBudget(), 0);
        }
        
        double totalCost = product.getPrice() * quantity;
        user.deductFromBudget(totalCost);
        user.addEcoPoints(Math.max(0, ecoPoints));
        
        // Small saving bonus if under budget threshold
        if (totalCost < user.getWeeklyBudget() * 0.2) {
            double saved = (user.getWeeklyBudget() * 0.2) - totalCost;
            user.addSavings(saved);
        }
        
        return new AdviceResponse(true, budgetMsg, ecoMsg, user.getRemainingBudget(), Math.max(0, ecoPoints));
    }
}