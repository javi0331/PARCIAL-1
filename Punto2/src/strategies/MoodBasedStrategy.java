package strategies;

import java.util.ArrayList;
import java.util.List;
import model.Content;
import strategy.RecommendationStrategy;

public class MoodBasedStrategy implements RecommendationStrategy {
    
    @Override
    public List<Content> recommend(String userContext) {
        List<Content> recommendations = new ArrayList<>();
        
        System.out.println(" -> Analizando estado de animo: " + userContext);
        
        if (userContext.toLowerCase().contains("happy")) {
            recommendations.add(new Content("FERXXO VOL 10 - Feid", "Musica", 60));
            recommendations.add(new Content("F*cks News - Podcast", "Podcast", 90));
        } else if (userContext.toLowerCase().contains("relaxed")) {
            recommendations.add(new Content("8 - Billie Eilish", "Musica", 30));
            recommendations.add(new Content("Enredados - Disney", "Pelicula", 110));
        } else {
            recommendations.add(new Content("Fast & Furious X", "Pelicula", 135));
            recommendations.add(new Content("Corridos tumbados - Playlist", "Musica", 50));
        }
        
        return recommendations;
    }
    
    @Override
    public String getStrategyName() {
        return "Basado en estado de animo";
    }
}