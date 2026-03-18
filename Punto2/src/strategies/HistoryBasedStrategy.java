package strategies;

import java.util.ArrayList;
import java.util.List;
import model.Content;
import strategy.RecommendationStrategy;

public class HistoryBasedStrategy implements RecommendationStrategy {
    
    @Override
    public List<Content> recommend(String userContext) {
        List<Content> recommendations = new ArrayList<>();
        
        System.out.println("  → Analizando Historial: " + userContext);
        
        recommendations.add(new Content("Avengers: Infinity war - Marvel", "Pelicula", 180));
        recommendations.add(new Content("SIXDO EP - Feid", "Music", 30));
        recommendations.add(new Content("TFT - Riot Games", "Videojuego", 90));
        
        return recommendations;
    }
    
    @Override
    public String getStrategyName() {
        return "Basado en historial";
    }
}