import observers.CommunicationsManager;
import observers.MobilityCoordinator;
import observers.TechnicalSupervisor;
import subject.MetroMovilData;

public class Main {
    
    public static void main(String[] args) {
 
        System.out.println("METROMOVIL - OBSERVER");
        
        MetroMovilData metroMovil = new MetroMovilData("MetroMovil");
        
        MobilityCoordinator carolina = new MobilityCoordinator("Carolina Niño");
        CommunicationsManager samuel = new CommunicationsManager("Samuel Pérez");
        TechnicalSupervisor roberto = new TechnicalSupervisor("Roberto Mena");
        
        System.out.println("\n--- Subscripcion");
        metroMovil.subscribe(carolina);
        metroMovil.subscribe(samuel);
        metroMovil.subscribe(roberto);
        
        System.out.println("\n\n--- Simulación");
        
        metroMovil.reportNewVehicle("S.I.T.P C-115 (Ruta C)");
        
        metroMovil.reportRouteChange("En ruta 12 mantenimiento");
        
        metroMovil.reportFailure("Movilizando equipo a estación 4");
        
        
        System.out.println("\n\n--- Desuscripcion - Simulación");
        metroMovil.unsubscribe(samuel);
        
        metroMovil.reportCongestion("Caracas con 13");
        
        System.out.println("\n\n" + "=".repeat(60));
        System.out.println("Simulación completa");
        System.out.println("=".repeat(60));
    }
}