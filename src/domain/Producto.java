package domain;


public abstract class Producto implements IVendible {
    private int id;
    private String nombre;
    private double precio;
    private static int contador = 1;
    
    public Producto(String nombre, double precio){
        this.id = contador++;
        this.nombre = nombre;
        this.precio = precio;
    }


    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public double getPrecio() {
        return precio;
    }
  
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double calcularDescuento(){
        return precio * 0.95;
    }

    @Override
    public String toString() {    
        return "Producto"+"\n-Id: "+ id +"\n-Nombre: "+ nombre +"\n-Precio: "+ precio;
    }


    
}
