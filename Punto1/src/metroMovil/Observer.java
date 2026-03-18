package metroMovil;

import model.Event;

public interface Observer {
    void update(Event event);
    String getName();
}