package context;

import java.util.List;
import model.Content;
import strategy.RecommendationStrategy;

public class User {
    private String name;
    private RecommendationStrategy strategy;
    
    public User(String name) {
        this.name = name;
    }
    
    public void setRecommendationStrategy(RecommendationStrategy strategy) {
        this.strategy = strategy;
        System.out.println("CHECK - " + name + " Cambiado a: " + strategy.getStrategyName());
    }
    
    public void getRecommendations(String context) {
        if (strategy == null) {
            System.out.println("No hay recomendación para " + name);
            return;
        }
        
        System.out.println("\n" + "─".repeat(60));
        System.out.println("USUARIO: " + name);
        System.out.println("ESTRATEGIA: " + strategy.getStrategyName());
        System.out.println("CONTEXTO: " + context);
        System.out.println("─".repeat(60));
        
        List<Content> recommendations = strategy.recommend(context);
        
        System.out.println("\nContenido recomendado:");
        for (int i = 0; i < recommendations.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + recommendations.get(i));
        }
        System.out.println();
    }
    
    public String getName() {
        return name;
    }
}