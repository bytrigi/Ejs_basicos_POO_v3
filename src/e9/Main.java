package e9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Producto arrayProductos[] = new Producto[4];
        arrayProductos[0] = new Producto("Kinder", 2);
        arrayProductos[1] = new Producto("Galletas Nutella", 5);
        arrayProductos[2] = new Producto("vBucks",20);
        arrayProductos[3] = new Producto("FH4",30);

        int value = 0;
        System.out.print("Introduce un precio: ");
        value = sc.nextInt();

        for (int i = 0; i < 4; i++) {
            if (arrayProductos[i].getPrice() > value){
                System.out.println(arrayProductos[i].getName() + ", " + arrayProductos[i].getPrice());
            }
        }
    }
}