package pizzas;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;

public class ValidarPedido implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String pizza = (String) execution.getVariable("nombrePizza");
        
        Long cantidadLong = (Long) execution.getVariable("cantidad"); 
        int cantidad = cantidadLong.intValue();

        boolean existePizza = BaseDatos.preciosPizzas.containsKey(pizza);
        boolean cantidadCorrecta = (cantidad >= 1 && cantidad <= 4);

        if (existePizza && cantidadCorrecta) {
            execution.setVariable("pedidoValido", true);
        } else {
            execution.setVariable("pedidoValido", false);
            String motivo = "";
            if (!existePizza) motivo += "La pizza " + pizza + " no existe. ";
            if (!cantidadCorrecta) motivo += "La cantidad debe ser entre 1 y 4.";
            execution.setVariable("motivoRechazo", motivo);
        }
    }
}