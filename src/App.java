import java.util.HashMap;
import java.util.Map;

public class App {
    public static void main(String[] args) throws Exception {
        Map<String, Producto> productos = new HashMap<>();
        productos.put("avena", new Producto("avena", 2.21));
        productos.put("garbanzos", new Producto("garbanzos", 2.39));
        productos.put("tomate", new Producto("tomate", 1.59));
        productos.put("jengibre", new Producto("jengibre", 3.13));
        productos.put("quinoa", new Producto("quinoa", 4.50));
        productos.put("guisantes", new Producto("guisantes", 1.60));


        Compra compra = new Compra();

        while (true) {
            System.out.print("Producto: ");
            String nombre = System.console().readLine();

            if (nombre.equalsIgnoreCase("fin")) {
                break;
            }

            System.out.print("Cantidad: ");
            int cantidad = Integer.parseInt(System.console().readLine());

            compra.añadirProducto(nombre, cantidad);
        }

        System.out.print("Introduzca código de descuento (INTRO si no tiene ninguno): ");
        String codigo = System.console().readLine();

        System.out.printf("Producto   Precio   Cantidad   Subtotal%n");
        System.out.printf("---------------------------------------%n");

        double total = 0;

        for(String nombre : compra.getCantidades().keySet()){
            Producto p = productos.get(nombre);
            int cantidad = compra.getCantidades().get(nombre);
            double subtotal = p.getPrecio() * cantidad;
            total += subtotal;

            System.out.printf("%-10s %6.2f %9d %10.2f%n",p.getNombre(), p.getPrecio(), cantidad, subtotal);
        }

        System.out.printf("---------------------------------------%n");

        double descuento = 0;
        if (codigo.equals("ECODTO")) {
            descuento = total * 0.10;
            System.out.printf("Descuento: %.2f%n", descuento);
            System.out.printf("---------------------------------------%n");
        }

        System.out.printf("TOTAL: %.2f%n", total - descuento);
    }
}
