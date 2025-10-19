package console;

import java.util.Scanner;

public abstract class crudConsola<Generic>  {

    protected final Scanner sc = new Scanner(System.in);

    public abstract void crear();
    public abstract void listar();
    public abstract void actualizar();
    public abstract void eliminar();

    public void mostrarOpciones() {
        System.out.println("Seleccione una opcion:");
        System.out.println("1. Crear");
        System.out.println("2. Listar");
        System.out.println("3. Actualizar");
        System.out.println("4. Eliminar");  
        System.out.println("5. Salir");
        System.out.println("Ingrese su opcion: ");

    }

    protected int leerEntero(String mensaje) {
        while(true){
            try{
                System.out.println(mensaje);
                String entrada = sc.nextLine();
                return Integer.parseInt(entrada);
            }
            catch(NumberFormatException e){
                System.out.println("Por favor ingrese un numero entero.");
            }
        }
    }

    protected double leerDouble(String mensaje) {
        while(true){
            try{
                System.out.println(mensaje);
                String entrada = sc.nextLine();
                return Double.parseDouble(entrada);
            }
            catch(NumberFormatException e){
                System.out.println("Por favor ingrese un numero valido.");
            }
        }
    }

    protected String leerString(String mensaje) {
        System.out.println(mensaje);
        return sc.nextLine();
    }


}
