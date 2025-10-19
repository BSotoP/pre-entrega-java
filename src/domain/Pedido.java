package domain;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Pedido {

    private LocalDateTime fecha;
    private int id;
    private Usuario usuario;
    private static int contador = 1;
    private ArrayList<Producto> productos;

    public Pedido(Usuario usuario, ArrayList<Producto> productos){
        this.id = contador++;
        this.usuario = usuario;
        this.productos = productos;
        this.fecha = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }
    
    public LocalDateTime getFecha() {
        return fecha;
    }

    public void listarProductos() {
        if(productos.isEmpty()){
            System.out.println("No hay productos en este pedido.");
            return;
        }else{
        for (Producto producto : productos) {
            System.out.println(producto.toString());
        }
        }
    }

  
    public void listarPedido() {    
        System.out.println("Pedido"+"\n-Id: "+ id +"\n-Usurio: "+ usuario.getNombre() +"\n-Productos: ");
        listarProductos();
    }

    
}
