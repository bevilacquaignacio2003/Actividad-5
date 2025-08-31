import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Producto> productos = new HashSet<>();

        Producto p1 = new Producto("001", "Laptop", 1500.0);
        Producto p2 = new Producto("002", "Mouse", 25.0);
        Producto p3 = new Producto("001", "Laptop Pro", 2000.0);
        Producto p4 = new Producto("003", "Teclado", 50.0);
        Producto p5 = new Producto("002", "Mouse Gamer", 40.0);

        productos.add(p1);
        productos.add(p2);
        productos.add(p3);
        productos.add(p4);
        productos.add(p5);

        for (Producto p : productos) {
            System.out.println(p);
        }
    }
}
