package strategies;

import java.util.ArrayList;
import java.util.List;
import model.Content;
import strategy.RecommendationStrategy;

public class TimeBasedStrategy implements RecommendationStrategy {
    
    @Override
    public List<Content> recommend(String userContext) {
        List<Content> recommendations = new ArrayList<>();
        
        System.out.println("  -> Buscando segun tu tiempo: " + userContext);
        
        try {
            int availableMinutes = Integer.parseInt(userContext.replaceAll("[^0-9]", ""));
            
            if (availableMinutes < 30) {
                recommendations.add(new Content("ROMANTICOS DE LUNES - Feid", "Music", 15));
                recommendations.add(new Content("Domingos de bajon - Martin Londoño", "Podcast", 25));
            } else if (availableMinutes < 90) {
                recommendations.add(new Content("Wandavision EP1 - Marvel", "Pelicula", 45));
                recommendations.add(new Content("League of Legends - Riot GAMES", "Videojuego", 60));
            } else {
                recommendations.add(new Content("Avengers: Endgame - Marvel", "Pelicula", 195));
                recommendations.add(new Content("Minecraft Java - Mojang", "Videojuego", 400));
            }
        } catch (Exception e) {
            recommendations.add(new Content("Lo más reproducido", "Pelicula", 195));
        }
        
        return recommendations;
    }
    
    @Override
    public String getStrategyName() {
        return "Basado en tiempo";
    }
}