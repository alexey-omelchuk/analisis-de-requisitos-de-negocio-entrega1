package pizzas;

import org.camunda.bpm.engine.delegate.DelegateTask;
import org.camunda.bpm.engine.delegate.TaskListener;
import java.util.HashMap;
import java.util.Map;

public class GuardarCliente implements TaskListener {
    @Override
    public void notify(DelegateTask delegateTask) {
        String email = (String) delegateTask.getExecution().getVariable("email");
        String nombre = (String) delegateTask.getExecution().getVariable("nombre");
        String telefono = (String) delegateTask.getExecution().getVariable("telefono");

        Map<String, String> nuevoCliente = new HashMap<>();
        nuevoCliente.put("nombre", nombre);
        nuevoCliente.put("telefono", telefono);

        BaseDatos.clientes.put(email, nuevoCliente);
    }
}