package com.smartshop.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.smartshop.agent.HybridAdvisor;
import com.smartshop.model.AdviceResponse;
import com.smartshop.model.Product;
import com.smartshop.model.UserProfile;

import jakarta.servlet.http.HttpSession;

@Controller
public class ShoppingController {
    private final Map<String, UserProfile> users = new ConcurrentHashMap<>();
    private final Map<String, List<Map<String, Object>>> carts = new ConcurrentHashMap<>();
    private final HybridAdvisor advisor = new HybridAdvisor();
    private final Map<String, Product> products = new LinkedHashMap<>();
    
    public ShoppingController() {
        // Product catalog
        Product avocado = new Product("🥑 Avocado", 2.49, "Produce");
        avocado.setDaysUntilExpiration(3);
        avocado.setCarbonFootprint(0.8);
        avocado.setLocal(false);
        products.put("avocado", avocado);
        
        Product apple = new Product("🍎 Local Apples (6)", 4.99, "Produce");
        apple.setDaysUntilExpiration(10);
        apple.setCarbonFootprint(0.2);
        apple.setLocal(true);
        products.put("apple", apple);
        
        Product milk = new Product("🥛 Organic Milk", 4.49, "Dairy");
        milk.setDaysUntilExpiration(5);
        milk.setCarbonFootprint(1.8);
        milk.setLocal(true);
        products.put("milk", milk);
        
        Product beef = new Product("🥩 Imported Beef Steak", 15.99, "Meat");
        beef.setDaysUntilExpiration(2);
        beef.setCarbonFootprint(12.5);
        beef.setLocal(false);
        products.put("beef", beef);
        
        Product chips = new Product("🍟 Potato Chips", 4.99, "Snacks");
        chips.setDaysUntilExpiration(60);
        chips.setCarbonFootprint(1.2);
        chips.setLocal(false);
        products.put("chips", chips);
        
        Product bread = new Product("🍞 Sourdough Bread", 5.49, "Bakery");
        bread.setDaysUntilExpiration(3);
        bread.setCarbonFootprint(0.6);
        bread.setLocal(true);
        products.put("bread", bread);
    }
    
    @GetMapping("/")
    public String home(HttpSession session, Model model) {
        String userId = getUserId(session);
        UserProfile user = getUser(userId);
        model.addAttribute("budget", user.getRemainingBudget());
        model.addAttribute("saved", user.getTotalSaved());
        model.addAttribute("ecoPoints", user.getEcoPoints());
        model.addAttribute("badges", user.getBadges());
        model.addAttribute("products", products.values());
        model.addAttribute("cart", getCart(userId));
        return "index";
    }
    
@PostMapping("/api/add")
@ResponseBody
public Map<String, Object> addItem(@RequestBody Map<String, String> payload, HttpSession session) {
    String userId = getUserId(session);
    String rawKey = payload.get("product").toLowerCase().trim();
    int quantity = Integer.parseInt(payload.getOrDefault("quantity", "1"));
    
    UserProfile user = getUser(userId);
    
    // Try exact match first
    Product product = products.get(rawKey);
    
    // If not found, try to match by name (case‑insensitive, partial)
    if (product == null) {
        for (Map.Entry<String, Product> entry : products.entrySet()) {
            if (entry.getValue().getName().toLowerCase().contains(rawKey) ||
                entry.getKey().equalsIgnoreCase(rawKey)) {
                product = entry.getValue();
                break;
            }
        }
    }
    
    if (product == null) {
        return Map.of("error", "Product not found: " + rawKey);
    }
    
    AdviceResponse advice = advisor.getAdvice(user, product, quantity);
    
    Map<String, Object> response = new HashMap<>();
    response.put("approved", advice.isApproved());
    response.put("budgetMessage", advice.getBudgetMessage());
    response.put("ecoMessage", advice.getEcoMessage());
    response.put("newBudget", advice.getNewBudget());
    response.put("ecoPoints", advice.getEcoPointsEarned());
    response.put("totalSaved", user.getTotalSaved());
    response.put("badges", user.getBadges());
    
    if (advice.isApproved()) {
        List<Map<String, Object>> cart = getCart(userId);
        Map<String, Object> cartItem = new HashMap<>();
        cartItem.put("name", product.getName());
        cartItem.put("price", product.getPrice());
        cartItem.put("quantity", quantity);
        cartItem.put("subtotal", product.getPrice() * quantity);
        cart.add(cartItem);
    }
    return response;
}
    
    @GetMapping("/api/cart")
    @ResponseBody
    public List<Map<String, Object>> getCartItems(HttpSession session) {
        return getCart(getUserId(session));
    }
    
    @PostMapping("/api/clear")
    @ResponseBody
    public Map<String, String> clearCart(HttpSession session) {
        carts.remove(getUserId(session));
        return Map.of("status", "cleared");
    }
    
    @GetMapping("/api/products")
    @ResponseBody
    public Collection<Product> getProducts() {
        return products.values();
    }
    
    private String getUserId(HttpSession session) {
        String id = (String) session.getAttribute("userId");
        if (id == null) {
            id = UUID.randomUUID().toString();
            session.setAttribute("userId", id);
        }
        return id;
    }
    
    private UserProfile getUser(String userId) {
        return users.computeIfAbsent(userId, UserProfile::new);
    }
    
    private List<Map<String, Object>> getCart(String userId) {
        return carts.computeIfAbsent(userId, k -> new ArrayList<>());
    }
}