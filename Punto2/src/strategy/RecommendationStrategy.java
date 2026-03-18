package strategy;

import model.Content;
import java.util.List;

public interface RecommendationStrategy {
    List<Content> recommend(String userContext);
    String getStrategyName();
}