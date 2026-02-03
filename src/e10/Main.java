package e10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Producto arrayProductos[] = new Producto[4];
        arrayProductos[0] = new Producto("Kinder", 2);
        arrayProductos[1] = new Producto("Galletas Nutella", 5);
        arrayProductos[2] = new Producto("vBucks",20);
        arrayProductos[3] = new Producto("FH4",30);

        int posObjMaxPrice = 0;
        int maxPrice = 0;

        for (int i = 0; i < 4; i++) {
            if (arrayProductos[i].getPrice() >= maxPrice){
                posObjMaxPrice = i;
            }
        }

        System.out.println(arrayProductos[posObjMaxPrice].getName() + ", " + arrayProductos[posObjMaxPrice].getPrice());
    }
}