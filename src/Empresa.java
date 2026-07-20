
import java.util.ArrayList;

public class Empresa {

static ArrayList <Empleado> empleados;

public Empresa() {
empleados = new ArrayList();
}

public void  addEmpleado(Empleado empleado) {
empleados.add(empleado);
}

}
