package model;

public class Event {
    private String type;
    private String description;
    private String timestamp;
    
    public Event(String type, String description) {
        this.type = type;
        this.description = description;
        this.timestamp = java.time.LocalDateTime.now().toString();
    }
    
    public String getType() {
        return type;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getTimestamp() {
        return timestamp;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s: %s", type, timestamp.substring(11, 19), description);
    }
}