package observers;

import model.Event;
import metroMovil.Observer;

public class MobilityCoordinator implements Observer {
    private String name;
    
    public MobilityCoordinator(String name) {
        this.name = name;
    }
    
    @Override
    public void update(Event event) {
        System.out.println("\n[Coordinadora de Movilidad] " + name + " recibe:");
        System.out.println(" -> " + event);
        
        if (event.getType().equals("Cambio_ruta") || event.getType().equals("Congestion")) {
            System.out.println("Ajuste de rutas");
        }
    }
    
    @Override
    public String getName() {
        return name;
    }
}