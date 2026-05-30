package com.smartshop.agent;

import com.smartshop.model.Product;

public class EcoGuardian {
    public String[] analyze(Product product, int quantity) {
        StringBuilder msg = new StringBuilder();
        int points = 0;
        
        if (product.getDaysUntilExpiration() <= 2) {
            msg.append("⚠️ WASTE: Expires in ").append(product.getDaysUntilExpiration()).append(" days! ");
            points -= 10;
        } else if (product.getDaysUntilExpiration() <= 5) {
            msg.append("🟡 Expires in ").append(product.getDaysUntilExpiration()).append(" days. ");
        } else {
            msg.append("✅ Long shelf life. ");
            points += 5;
        }
        
        if (product.getCarbonFootprint() > 3.0) {
            msg.append("🌍 HIGH CO₂ (").append(product.getCarbonFootprint()).append("kg). ");
            points -= 15;
        } else if (product.getCarbonFootprint() > 1.5) {
            msg.append("🟡 Medium CO₂. ");
        } else {
            msg.append("🌿 Low CO₂! ");
            points += 10;
        }
        
        if (!product.isLocal()) {
            msg.append("✈️ Imported (higher impact). ");
            points -= 5;
        } else {
            msg.append("🏠 Local product! ");
            points += 5;
        }
        
        if (product.getCategory().equalsIgnoreCase("Produce")) {
            msg.append("🥬 Plant-based bonus! ");
            points += 10;
        } else if (product.getCategory().equalsIgnoreCase("Meat")) {
            msg.append("🥩 Meat has high footprint. ");
            points -= 10;
        }
        
        return new String[]{msg.toString(), String.valueOf(points)};
    }
}