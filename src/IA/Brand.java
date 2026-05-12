package IA;

public class Brand {
    private int id_brand;
    private String name_brand;

    public Brand(int id_brand, String name_brand) {
        this.id_brand=id_brand;
        this.name_brand=name_brand;
    }

    public int getId_brand() {
        return id_brand;
    }

    public String getName_brand() {
        return name_brand;
    }

    @Override
    public String toString() {
        return  name_brand;
    }
}
