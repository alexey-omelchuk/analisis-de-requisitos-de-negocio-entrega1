package pizzas;

import java.util.HashMap;
import java.util.Map;

public class BaseDatos {
    public static Map<String, Map<String, String>> clientes = new HashMap<>();

    public static Map<String, Double> preciosPizzas = new HashMap<>();

    static {
        preciosPizzas.put("Margarita", 10.0);
        preciosPizzas.put("4 quesos", 12.0);
        preciosPizzas.put("Barbacoa", 12.0);
        preciosPizzas.put("Carbonara", 12.0);
        preciosPizzas.put("Hawaiana", 12.0);
        
    }
}
