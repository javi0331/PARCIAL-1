package observers;

import model.Event;
import metroMovil.Observer;

public class CommunicationsManager implements Observer {
    private String name;
    
    public CommunicationsManager(String name) {
        this.name = name;
    }
    
    @Override
    public void update(Event event) {
        System.out.println("\n[Manager de comunicaciones] " + name + " recibe:");
        System.out.println(" ->" + event);
        
        if (event.getType().equals("Nuevo Vehiculo") || event.getType().equals("Interrupción de servicio")) {
            System.out.println(" Preparando actualización...");
        }
    }
    
    @Override
    public String getName() {
        return name;
    }
}