package IA;

public class Type {
    private int id_type;
    private String type_name;

    public Type(int id_type, String type_name) {
        this.id_type=id_type;
        this.type_name=type_name;
    }

    public int getId_type() {
        return id_type;
    }

    public String getName_type() {
        return type_name;
    }

    @Override
    public String toString() {
        return type_name;
    }
}
