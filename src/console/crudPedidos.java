package console;

import java.util.ArrayList;

import domain.Pedido;
import domain.Producto;
import domain.Usuario;

public class crudPedidos  extends crudConsola<Pedido> {
    private final ArrayList<Producto> productos;
    private final ArrayList<Usuario> personas;
    private ArrayList<Pedido> pedidos;

    


    public crudPedidos(ArrayList<Usuario> personas, ArrayList<Producto> productos, ArrayList<Pedido> pedidos) {
        this.pedidos = pedidos;
        this.personas = personas;
        this.productos = productos;
        
    }



    @Override
    public void crear() {
        System.out.println("Seleccione el usuario para el pedido:");
        if (personas.isEmpty()) {
            System.out.println("No hay usuarios disponibles. Cree uno primero.");
            return;
        }
        for(Usuario per : personas){
              System.out.println(per.getId() + ". " + per.getApellido() + ", " + per.getNombre());
        }
        int idUsuario = leerEntero("Ingrese el ID del usuario: ");
        Usuario usuarioSeleccionado = personas.stream()
                .filter(per -> per.getId() == idUsuario)
                .findFirst()
                .orElse(null);
        if(usuarioSeleccionado == null){
            System.out.println("Usuario no encontrado. Pedido no creado.");
            return;
        }
        ArrayList<Producto> productosSeleccionados = new ArrayList<>();
        boolean agregarMas = true;

        while(agregarMas){
            System.out.println("Seleccione un producto para agregar al pedido:");
            if (productos.isEmpty()) {
                System.out.println("No hay productos disponibles. Cree uno primero.");
                return;
            }
            for(Producto prod : productos){
                  System.out.println(prod.getId() + ". " + prod.getNombre() + " - $" + prod.getPrecio());
            }
            int idProducto = leerEntero("Ingrese el ID del producto a agregar al pedido (0 para finalizar): ");
        
            if(idProducto == 0){
                agregarMas = false;
                continue;
            }
            Producto productoSeleccionado = productos.stream()
                    .filter(prod -> prod.getId() == idProducto)
                    .findFirst()
                    .orElse(null);
            if(productoSeleccionado != null){
                productosSeleccionados.add(productoSeleccionado);
                System.out.println("Producto agregado.");
            } else {
                System.out.println("Producto no encontrado.");
            }
        }

        if(productosSeleccionados.isEmpty()){
            System.out.println("No se agregaron productos al pedido. Pedido no creado.");
            return;
        }else{
            Pedido nuevoPedido = new Pedido(usuarioSeleccionado, productosSeleccionados);
            pedidos.add(nuevoPedido);
            System.out.println("Pedido creado exitosamente con ID: " + nuevoPedido.getId());
    
        }

        



    }

    @Override
    public void listar() {
        for(Pedido pedido : pedidos){
            pedido.listarPedido();
            System.out.println("-------------------");
        }
    }

    @Override
    public void actualizar() {
        listarPedidosPorId();
        int idPedido = leerEntero("Ingrese el ID del pedido a actualizar: ");
        Pedido pedidoSeleccionado = pedidos.stream()
                .filter(ped -> ped.getId() == idPedido)
                .findFirst()
                .orElse(null);

        if(pedidoSeleccionado == null){
            System.out.println("Pedido no encontrado. Actualizacion fallida.");
            return;
        }else{
                
                
                int opcion;
                do{

                    System.out.println("1) Actualizar Productos");
                    System.out.println("2) Actualizar Usuario");
                    System.out.println("3) Salir:");
                    opcion = leerEntero("Ingrese una opcion: ");


                    switch(opcion){
                    case 1:
                        ArrayList<Producto> nuevosProductos = new ArrayList<>();
                        nuevosProductos = pedidoSeleccionado.getProductos();
                        boolean agregarMas = true;

                        while(agregarMas){
                            System.out.println("Seleccione un producto para agregar al pedido:");
                            if (productos.isEmpty()) {
                                System.out.println("No hay productos disponibles. Cree uno primero.");
                                return;
                            }
                            for(Producto prod : productos){
                                  System.out.println(prod.getId() + ". " + prod.getNombre() + " - $" + prod.getPrecio());
                            }
                            int idProducto = leerEntero("Ingrese el ID del producto a agregar al pedido (0 para finalizar): ");
                        
                            if(idProducto == 0){
                                agregarMas = false;
                                continue;
                            }
                            Producto productoSeleccionado = productos.stream()
                                    .filter(prod -> prod.getId() == idProducto)
                                    .findFirst()
                                    .orElse(null);
                            if(productoSeleccionado != null){
                                nuevosProductos.add(productoSeleccionado);
                                System.out.println("Producto agregado.");
                            } else {
                                System.out.println("Producto no encontrado.");
                            }
                        }

                        if(nuevosProductos.isEmpty()){
                            System.out.println("No se agregaron productos al pedido. Actualizacion fallida.");
                            return;
                        } else {
                            pedidoSeleccionado.setProductos(nuevosProductos);
                            System.out.println("Productos del pedido actualizados exitosamente.");
                        }
                        break;
                    case 2:
                        System.out.println("Seleccione el nuevo usuario para el pedido:");
                        for(Usuario per : personas){
                              System.out.println(per.getId() + ". " + per.getApellido() + ", " + per.getNombre());
                        }
                        int idUsuario = leerEntero("Ingrese el ID del usuario: ");
                        Usuario nuevoUsuario = personas.stream()
                                .filter(per -> per.getId() == idUsuario)
                                .findFirst()
                                .orElse(null);
                        if(nuevoUsuario == null){
                            System.out.println("Usuario no encontrado. Actualizacion fallida.");
                            return;
                        } else {
                            pedidoSeleccionado.setUsuario(nuevoUsuario);
                            System.out.println("Usuario del pedido actualizado exitosamente.");
                        }
                        break;
                    default:
                        System.out.println("Opcion invalida.");
                    }

                }while(opcion != 3);

                
        }
    }

    @Override
    public void eliminar() {
        listarPedidosPorId();
        int idPedido = leerEntero("Ingrese el ID del pedido a eliminar: ");
        boolean eliminado = pedidos.removeIf(ped -> ped.getId() == idPedido);
        System.out.println(eliminado ? "Pedido eliminado exitosamente." : "Pedido no encontrado. Eliminacion fallida.");
    }

    

    public void listarPedidosPorId(){
        System.out.println("Listado de Pedidos por ID:");
        if(pedidos.isEmpty()){
            System.out.println("No hay pedidos disponibles.");
            return;
        }
        for (Pedido ped : pedidos) {
           System.out.println(ped.getId() + ". Pedido de " + ped.getUsuario().getNombre() + " " + ped.getUsuario().getApellido());
        }
    }
}
