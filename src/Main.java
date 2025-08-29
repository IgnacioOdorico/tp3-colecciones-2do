import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set <Producto> productos = new HashSet<>();
        Producto p1 = new Producto("0001","teclado mecanico 60%");
        Producto p2 = new Producto("0002","monitor 27¨ ");
        Producto p3 = new Producto("0003","mause gamer redragon 7mil dpi");
        //el q se re pite
        Producto p4 = new Producto("0001","teclado");

        productos.add(p1);
        productos.add(p2);
        productos.add(p3);
        //el que se repite
        productos.add(p4);

        for (Producto p: productos){
            System.out.println(p);
        }




    }
}