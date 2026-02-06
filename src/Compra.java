import java.util.HashMap;
import java.util.Map;
public class Compra {
    private Map<String, Integer> cantidades;

    public Compra(){
        cantidades = new HashMap<>();
    }

    public void añadirProducto(String nombre, int cantidad){
        cantidades.put(nombre, cantidades.getOrDefault(nombre, 0) + cantidad);
    }

    public Map<String, Integer> getCantidades(){
        return cantidades;
    }
}
