package pizzas;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import java.util.Map;

public class BuscarCliente implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) throws Exception {
        String email = (String) execution.getVariable("email");
        
        if (BaseDatos.clientes.containsKey(email)) {
            execution.setVariable("clienteExiste", true);
            
            Map<String, String> datos = BaseDatos.clientes.get(email);
            execution.setVariable("nombre", datos.get("nombre"));
            execution.setVariable("telefono", datos.get("telefono"));
        } else {
            execution.setVariable("clienteExiste", false);
        }
    }
}