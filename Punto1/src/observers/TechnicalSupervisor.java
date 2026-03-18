package observers;

import model.Event;
import metroMovil.Observer;

public class TechnicalSupervisor implements Observer {
    private String name;
    
    public TechnicalSupervisor(String name) {
        this.name = name;
    }
    
    @Override
    public void update(Event event) {
        System.out.println("\n[Supervisor Tecnico] " + name + " recibe:");
        System.out.println(" -> " + event);
        
        if (event.getType().equals("Mantenimiento") || event.getType().equals("Falla")) {
            System.out.println("Enviando equipo de ayuda");
        }
    }
    
    @Override
    public String getName() {
        return name;
    }
}