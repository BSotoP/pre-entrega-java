import java.util.*;

import domain.Categoria;
import domain.Pedido;
import domain.Persona;
import domain.Producto;
import domain.Usuario;
import console.crudCategorias;
import console.crudPedidos;
import console.crudProductos;
import console.crudUsuarios;

public class App {
    public static void main(String[] args) throws Exception {

    final ArrayList<Producto> productos = new ArrayList<>();
    final ArrayList<Categoria> categorias = new ArrayList<>();;

    final ArrayList<Pedido> pedidos = new ArrayList<>();
    final ArrayList<Usuario> personas = new ArrayList<>();
    

    Persona persona1 = new Persona("Juan", "Perez");
    Persona persona2 = new Persona("Maria", "Gomez");
    personas.add(persona1);
    personas.add(persona2);
    Categoria categoria_electronica = new Categoria("Electronica");
    Categoria categoria_ropa = new Categoria("Ropa");
    categorias.add(categoria_ropa);
    categorias.add(categoria_electronica);
    
    Scanner sc = new Scanner(System.in);
    System.out.println("========================================");
    System.out.println("======   Ejercicio Pre Entrega   =======");
    System.out.println("========================================");

    
    Boolean seguirMenu = true;
    int opcion=-1;

    final crudProductos crudProductos = new crudProductos(categorias, productos);
    final crudCategorias crudCategorias = new crudCategorias(categorias);
    final crudPedidos crudPedidos = new crudPedidos(personas, productos, pedidos);
    final crudUsuarios crudUsuarios = new crudUsuarios(personas);
    while(seguirMenu){
        System.out.println("\n=== Menú Principal ===");
        System.out.println("1. Crud Productos");
        System.out.println("2. Crud Categorias");
        System.out.println("3. Crud Usuarios");
        System.out.println("4. Crud Pedidos");
        System.out.println("0. Salir");

        try{
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            opcion = -1; // Opción inválida
        }    
      
        switch(opcion){
            case 1:
                int opcionCrudProductos;
                do{
                    crudProductos.mostrarOpciones();
                    try{
                        System.out.print("Seleccione una opción: ");
                        opcionCrudProductos = Integer.parseInt(sc.nextLine());
                    }catch (NumberFormatException e) {
                    opcionCrudProductos = -1; // Opción inválida
                    } 

                    switch (opcionCrudProductos) {
                        case 1: 
                            crudProductos.crear();
                            break;
                        case 2:
                            crudProductos.listar();
                            break;
                        case 3:
                            crudProductos.actualizar();
                            break;
                        case 4:
                            crudProductos.eliminar();
                            break;
                        case 5:
                            System.out.println("Regresando al menú principal.");
                            break;
                        default:
                            System.out.println("Opción inválida");
                            break;
                    }


                }while (opcionCrudProductos != 5);
                break;
            case 2:
                int opcionCrudCategroria;
                do{
                    crudCategorias.mostrarOpciones();
                    try{
                        System.out.print("Seleccione una opción: ");
                        opcionCrudCategroria = Integer.parseInt(sc.nextLine());
                    }catch (NumberFormatException e) {
                    opcionCrudCategroria = -1; // Opción inválida
                    } 

                    switch (opcionCrudCategroria) {
                        case 1: 
                            crudCategorias.crear();
                            break;
                        case 2:
                            crudCategorias.listar();
                            break;
                        case 3:
                            crudCategorias.actualizar();
                            break;
                        case 4:
                            crudCategorias.eliminar();
                            break;
                        case 5:
                            System.out.println("Regresando al menú principal.");
                            break;
                        default:
                            System.out.println("Opción inválida");
                            break;
                    }


                }while (opcionCrudCategroria != 5);
                break;
            



            case 3:
            int opcionCrudUsuarios;

            
            do{
                crudUsuarios.mostrarOpciones();
                try{
                        System.out.print("Seleccione una opción: ");
                        opcionCrudUsuarios = Integer.parseInt(sc.nextLine());
                    }catch (NumberFormatException e) {
                        opcionCrudUsuarios = -1; // Opción inválida
                    } 
                switch (opcionCrudUsuarios) {
                    case 1: 
                        crudUsuarios.crear();
                        break;
                    case 2:
                        crudUsuarios.listar();
                        break;
                    case 3:
                        crudUsuarios.actualizar();
                        break;
                    case 4:
                        crudUsuarios.eliminar();
                        break;
                    case 5:
                        System.out.println("Regresando al menú principal.");
                        break;
                    default:
                        System.out.println("Opción inválida");
                        break;
                }
            }while(opcionCrudUsuarios!=5);
                break;
            case 4:
            int opcionCrudPedidos;

            
            do{
                crudPedidos.mostrarOpciones();
                try{
                        System.out.print("Seleccione una opción: ");
                        opcionCrudPedidos = Integer.parseInt(sc.nextLine());
                    }catch (NumberFormatException e) {
                        opcionCrudPedidos = -1; // Opción inválida
                    } 
                switch (opcionCrudPedidos) {
                    case 1: 
                        crudPedidos.crear();
                        break;
                    case 2:
                        crudPedidos.listar();
                        break;
                    case 3:
                        crudPedidos.actualizar();
                        break;
                    case 4:
                        crudPedidos.eliminar();
                        break;
                    case 5:
                        System.out.println("Regresando al menú principal.");
                        break;
                    default:
                        System.out.println("Opción inválida");
                        break;
                }
            }while(opcionCrudPedidos!=5);
                break;
            case 0:
                seguirMenu = false;
                sc.close();
                System.out.println("Saliendo del programa. ¡Hasta luego!");
                break;
            default:
                System.out.println("Opcion invalida. Por favor intente de nuevo.");
        }
    }



}

}
