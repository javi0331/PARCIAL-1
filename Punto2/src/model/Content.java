package model;

public class Content {
    private String title;
    private String type;
    private int duration;
    
    public Content(String title, String type, int duration) {
        this.title = title;
        this.type = type;
        this.duration = duration;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getType() {
        return type;
    }
    
    public int getDuration() {
        return duration;
    }
    
    @Override
    public String toString() {
        return String.format("%s (%s - %d min)", title, type, duration);
    }
}