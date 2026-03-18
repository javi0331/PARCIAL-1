import context.User;
import strategies.*;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("-> STREAMZONE");

        User alice = new User("Profe José Joaquin Bocanegra");
        
        System.out.println("--- Caso 1: Estrategia basada en el historial");
        alice.setRecommendationStrategy(new HistoryBasedStrategy());
        alice.getRecommendations("Previously watched: Sci-Fi movies");
        
        System.out.println("\n--- Caso 2: Estrategia basada en popularidad");
        alice.setRecommendationStrategy(new PopularityBasedStrategy());
        alice.getRecommendations("Muestrame lo más visto esta semana");
        
        System.out.println("\n--- Caso 3: Estrategia basada en tiempo");
        alice.setRecommendationStrategy(new TimeBasedStrategy());
        alice.getRecommendations("1h Disponible");
        
        System.out.println("\n--- Caso 4: Estrategia basada en estado de animo");
        alice.setRecommendationStrategy(new MoodBasedStrategy());
        alice.getRecommendations("Relajado esta noche");
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Simulacion completada!");
        System.out.println("=".repeat(60));
    }
    
}