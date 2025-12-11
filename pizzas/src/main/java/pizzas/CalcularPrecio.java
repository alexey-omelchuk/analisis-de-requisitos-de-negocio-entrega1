package pizzas;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;

public class CalcularPrecio implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String pizza = (String) execution.getVariable("nombrePizza");
        Long cantidadLong = (Long) execution.getVariable("cantidad");
        int cantidad = cantidadLong.intValue();
        
        double precioUnidad = BaseDatos.preciosPizzas.get(pizza);
        double descuento = 0.0; 

        
        if (pizza.equals("Margarita")) {
            descuento = 0.05; 
        } else if (pizza.equals("Hawaiana")) {
            descuento = 0.0; 
        } else {
            
            if (cantidad == 2) descuento = 0.10;
            else if (cantidad == 3) descuento = 0.20;
            else if (cantidad == 4) descuento = 0.30;
        }

        double precioBruto = precioUnidad * cantidad;
        double montoDescuento = precioBruto * descuento;
        double precioFinal = precioBruto - montoDescuento;

        execution.setVariable("precioTotal", precioFinal);
        execution.setVariable("descuentoAplicado", (descuento * 100) + "%");
    }
}
