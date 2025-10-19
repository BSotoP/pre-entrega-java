package console;

import java.util.ArrayList;

import domain.Articulo;
import domain.Categoria;
import domain.Producto;
import domain.Servicio;


public class crudProductos extends crudConsola<Producto> {
    private final ArrayList<Producto> productos;
    private final ArrayList<Categoria> categorias;

    public crudProductos(ArrayList<Categoria> categorias, ArrayList<Producto> productos) {
        this.categorias = categorias;
        this.productos = productos;
    }

    @Override
    public void crear() {
        System.out.println("1. Crear Articulo");
        System.out.println("2. Crear Servicio");

        int opcion = leerEntero("Ingrese una opcion: ");
        if (opcion == 1) {
            String nombreArticulo = leerString("Nombre del articulo: ");
            double precioArticulo = leerDouble("Precio del articulo: ");
            int stockArticulo;
            do{
                stockArticulo = leerEntero("Stock del articulo: ");
                if(stockArticulo <= 0){
                System.out.println("El stock no puede ser negativo.");
                }
            
            }
            while(stockArticulo <= 0);


            if (categorias.isEmpty()) {
                System.out.println("No hay categorías. Creá una primero.");
                return;
            }


            System.out.println("Seleccione la categoria del articulo: ");
                for(Categoria cat : categorias){
                    System.out.println(cat.getId() + ". " + cat.getNombre());
                }
                int idCategoria = leerEntero("Ingrese el ID de la categoria: ");
                Categoria categoriaSeleccionada = null;
                for(Categoria cat : categorias){
                    if(cat.getId() == idCategoria){
                        categoriaSeleccionada = cat;
                        break;
                    }
                }
                if(categoriaSeleccionada != null){
                    Articulo articulo = new Articulo(nombreArticulo, 
                                                     precioArticulo, 
                                                     categoriaSeleccionada,
                                                     stockArticulo);
                    productos.add(articulo);
                    System.out.println("Articulo creado exitosamente.");
                } else {
                    System.out.println("Categoria no encontrada. Articulo no creado.");
                }
            }  else if (opcion == 2) {
                    String nombreServicio = leerString("Nombre del servicio: ");
                    double precioServicio = leerDouble("Precio del servicio: ");
                    int duracionServicio = leerEntero("Duracion del servicio (en minutos): ");
                    Servicio servicio = new Servicio(nombreServicio, precioServicio, duracionServicio);
                    productos.add(servicio);

                    System.out.println("Servicio creado exitosamente.");
            } else {
                System.out.println("Opcion invalida.");
            }
                

            
        
    }

    @Override
    public void listar() {
        if(productos.isEmpty()){
            System.out.println("No hay productos para mostrar.");
            return;
        }
        for(Producto producto : productos){
            System.out.println(producto.toString());
            System.out.println("-------------------");
        }

        
    }

    @Override
    public void actualizar() {
        if(productos.isEmpty()){
            System.out.println("No hay productos para mostrar.");
            return;
        }else {

            listarProductosOpcion();

            int idProducto = leerEntero("Ingrese el ID del producto a actualizar: ");
            Producto productoSeleccionado = null;
            for(Producto prod : productos){
                if(prod.getId() == idProducto){
                    productoSeleccionado = prod;
                    break;
                }
            }
            if(productoSeleccionado != null){
                String nuevoNombre = leerString("Ingrese el nuevo nombre (actual: " + productoSeleccionado.getNombre() + "): ");
                double nuevoPrecio = leerDouble("Ingrese el nuevo precio (actual: " + productoSeleccionado.getPrecio() + "): ");
                productoSeleccionado.setNombre(nuevoNombre);
                productoSeleccionado.setPrecio(nuevoPrecio);
            


                if(productoSeleccionado instanceof Articulo){
                    Articulo articulo = (Articulo)productoSeleccionado;

                    int stockArticulo;
                    do{
                    stockArticulo = leerEntero("Stock del articulo (actual: " + articulo.getStock() + "): ");
                        if(stockArticulo <= 0){
                            System.out.println("El stock no puede ser negativo.");
                        }
                    }while(stockArticulo <= 0);
                    articulo.setStock(stockArticulo);
                    System.out.println("¿Quiere cambiar la categoria?: ");
                    System.out.println("1. Sí ");
                    System.out.println("2. No");
                    int opcionCambiarCat = leerEntero("Ingrese una opcion: ");

                    if(opcionCambiarCat == 1){

                    
                        System.out.println("Seleccione la nueva categoria del articulo (actual: " + articulo.getCategoria().getNombre() + "): ");
                        for(Categoria cat : categorias){
                            System.out.println(cat.getId() + ". " + cat.getNombre());
                        }
                        int idCategoria = leerEntero("Ingrese el ID de la nueva categoria: ");
                        Categoria nuevaCategoria = null;
                        for(Categoria cat : categorias){
                            if(cat.getId() == idCategoria){
                            nuevaCategoria = cat;
                            break;
                            }
                        }
                        if(nuevaCategoria != null){
                            articulo.setCategoria(nuevaCategoria);
                        }else {
                        System.out.println("Categoria no encontrada. Categoria no actualizada.");
                        }
                } 
                if (productoSeleccionado instanceof Servicio){
                    Servicio servicio = (Servicio) productoSeleccionado;
                    System.out.println("¿Quiere cambair la duracion?: ");
                    System.out.println("1. Sí ");
                    System.out.println("2. No");
                    int opcionCambiarDuracion = leerEntero("Ingrese una opcion: ");
                    if(opcionCambiarDuracion==1){
                        int nuevaDuracion = leerEntero("Ingrese la nueva duracion en minutos (actual: " + servicio.getDuracion() + "): ");
                        servicio.setDuracion(nuevaDuracion);
                    }
                    
                   
                }




                System.out.println("Producto actualizado exitosamente.\n" + productoSeleccionado.toString());
            } else {
                System.out.println("Producto no encontrado.");
            }
            }
        
        }
        
    }

    @Override
    public void eliminar() {
        listarProductosOpcion();
        int idProducto = leerEntero("Ingrese el ID de la nueva categoria: ");
        boolean eliminado = productos.removeIf(prod -> prod.getId() == idProducto);
        System.out.println(eliminado? "Producto eliminado.": "Producto no encontrado. Eliminacion fallida.");
       
        
    }


    public void listarProductosOpcion() {
        if(productos.isEmpty()){
            System.out.println("No hay productos para mostrar.");
            return;
        }
        for(Producto producto : productos){
            System.out.println(producto.getId() + ". " + producto.getNombre());
        }
    }

}
