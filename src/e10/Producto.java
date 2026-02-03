package e10;

public class Producto {
    private String name;
    private int price;

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public Producto(String inputName, int inputPrice){
        this.name = inputName;
        this.price = inputPrice;
    }
}
