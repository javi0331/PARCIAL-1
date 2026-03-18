package strategies;

import java.util.ArrayList;
import java.util.List;
import model.Content;
import strategy.RecommendationStrategy;

public class PopularityBasedStrategy implements RecommendationStrategy {
    
    @Override
    public List<Content> recommend(String userContext) {
        List<Content> recommendations = new ArrayList<>();
        
        System.out.println(" -> Buscando lo más reproducido");
        
        recommendations.add(new Content("Zootopia 2 - Disney", "Pelicula", 120));
        recommendations.add(new Content("Intershibuya La mafia - Feid", "Musica", 45));
        recommendations.add(new Content("Valorant - Riot GAMES", "Videojuego", 500));
        
        return recommendations;
    }
    
    @Override
    public String getStrategyName() {
        return "Basado en lo más reproducido";
    }
}