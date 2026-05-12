package IA;

public class Lips extends Product {
    public Lips(int id_product, String name, String des, int price, String type, String mua, String brand) {
        super(id_product, name, des, price, type, mua, brand);
    }
//getters
    @Override
    public int getID() {return id_product;}
    public String getName() {
        return name;
    }

    public String getDes() {
        return des;
    }

    public String getPrice() {
        return String.valueOf(price);
    }

    public String getType() {
        return type;
    }

    public String getMua() {
        return mua;
    }

    public String getBrand() {
        return brand;
    }

//setters
    public void setID(int id_product){this.id_product=id_product;}
    public void setName(String name){
        this.name=name;
     }
     public void setDes(String des){
        this.des=des;
     }
     public void setPrice(int price){
        this.price=price;
     }
     public void setType(String type){
        this.type=type;
     }
     public void setMua(String mua){
        this.mua=mua;
     }
     public void setBrand(String brand){
        this.brand=brand;
     }

     //toString


    @Override
    public String toString() {
        return "Lips{" +
                "name='" + name + '\'' +
                ", des='" + des + '\'' +
                ", price=" + price +
                ", id_product=" + id_product +
                ", type='" + type + '\'' +
                ", mua='" + mua + '\'' +
                ", brand='" + brand + '\'' +
                '}';
    }
}
