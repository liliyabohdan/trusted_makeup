package IA;

public abstract class Product {
   protected String name;
    protected String des;
    protected int price;
    protected int id_product;

    protected String type;
    protected String mua;
    protected String brand;


    public Product(int id_product, String name, String des, int price, String type, String mua, String brand){
        this.id_product=id_product;
        this.name=name;
        this.des=des;
        this.price=price;
        this.type=type;
        this.mua=mua;
        this.brand=brand;
    }
    abstract public int getID();
    abstract public String getName();
    abstract public String getDes();
    abstract public String getPrice();
    abstract public String getType();
    abstract public String getMua();
    abstract public String getBrand();

    abstract public void setID(int id_product);
    abstract public void setName(String name);
    abstract public void setDes(String des);
    abstract public void setPrice(int price);
    abstract public void setType(String type);
    abstract public void setMua(String mua);
    abstract public void setBrand(String brand);

}
