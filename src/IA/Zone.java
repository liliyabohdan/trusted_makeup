package IA;

public class Zone {
    private int id_zone;
    private String name_zone;

    public Zone(int id_zone, String name_zone) {
        this.id_zone = id_zone;
        this.name_zone = name_zone;
    }

    public int getId_zone() {
        return id_zone;
    }

    public String getName_zone() {
        return name_zone;
    }

    @Override
    public String toString() {
        return  name_zone;
    }
}
