
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int opcion;
        Scanner sc = new Scanner(System.in);
        Empresa empresa = new Empresa();

        System.out.println("Sistema de Manejo de Empleados");

        do  {
            System.out.println("1- Agregar Empleado");
            System.out.println("2- Pagar Empleado");
            System.out.println("3- Lista de Empleados");
            System.out.println("4- Sub Menu especifico");
            System.out.println("5- Salir");
            System.out.print("Escoja Opción: ");
            opcion = sc.nextInt();

            switch (opcion){
                case 1:
                hire();
                break;
                case 2:
                pay();
                case 3:
                list();
                break;
                case 4:
                submenu();

            }
        }
        while(opcion != 5);

        void hire(){

            int cod;
            String tipo;
            System.out.print("Ingrese el codigo del empleado a contratar: ");
            cod = sc.nextInt();
            System.out.print("Tipo de empleado (Comun, Hora, Venta, Temporal):");
            tipo = sc.next();


        }

          void pay{
            int codigo;
            System.out.print("Ingrese el código del empleado: ");


        }

          void list(){
        for (int i = 0; i < Empresa.empleados.size(); i++)
        }

          void submenu(){

        }

        do{

            System.out.println("1-Fecha Fin Contrato a Temporales");
            System.out.println("2-Ingresar Venta");
            System.out.println("3-Ingresar Horas de Trabajo");
            System.out.println("4-Regresar al Menu Principal");
            System.out.print("Escoja Opcion: ");
            opcion= sc.nextInt();
            switch(opcion){

                case 1:
                    setFin();
                    break;

                case 2:
                    ventas();
                    break;
                case 3:
                    horas();
            }

        }while(opcion!=4);

    }

    }
}