package IA;

public class MUA {
    private int id_mua;
    private String name_mua;

    public MUA(int id_mua, String name_mua) {
        this.id_mua = id_mua;
        this.name_mua = name_mua;
    }

    public int getId_mua() {
        return id_mua;
    }

    public String getName_mua() {
        return name_mua;
    }

    @Override
    public String toString() {
        return  name_mua;
    }

}
