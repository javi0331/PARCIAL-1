package subject;

import model.Event;
import metroMovil.Observer;
import java.util.ArrayList;
import java.util.List;

public class MetroMovilData {
    private List<Observer> observers = new ArrayList<>();
    private String systemName;
    
    public MetroMovilData(String systemName) {
        this.systemName = systemName;
    }
    
    public void subscribe(Observer observer) {
        observers.add(observer);
        System.out.println("CHECK " + observer.getName() + " Suscrito a " + systemName);
    }
    
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
        System.out.println("CHECK " + observer.getName() + " Desuscrito a " + systemName);
    }
    
    public void notifyObservers(Event event) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Evento: " + event.getType());
        System.out.println("=".repeat(60));
        
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
    
    public void reportNewVehicle(String vehicleInfo) {
        Event event = new Event("Nuevo Vehiculo", "Nuevo vehiculo eléctrico ha llegado: " + vehicleInfo);
        notifyObservers(event);
    }
    
    public void reportRouteChange(String routeInfo) {
        Event event = new Event("Cambio_ruta", "Ruta ha cambiado: " + routeInfo);
        notifyObservers(event);
    }
    
    public void reportCongestion(String location) {
        Event event = new Event("Congestion", "Trafico detectado: " + location);
        notifyObservers(event);
    }
    
    public void reportMaintenance(String details) {
        Event event = new Event("Mantenimiento", "Mantenimiento requerido: " + details);
        notifyObservers(event);
    }
    
    public void reportFailure(String details) {
        Event event = new Event("Fallo", "Fallo de sistema detectado: " + details);
        notifyObservers(event);
    }
    
    public void reportServiceInterruption(String reason) {
        Event event = new Event("Interrupcion_Servicio", "Servicio interrumpido: " + reason);
        notifyObservers(event);
    }
}