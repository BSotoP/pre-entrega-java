package domain;

public class Servicio extends Producto {
    private int duracionMinutos; // Duración en minutos

    public Servicio(String nombre, double precio, int duracion) {
        super(nombre, precio);
        this.duracionMinutos = duracion;
    }

    public int getDuracion() {
        return duracionMinutos;
    }

    public void setDuracion(int duracion) {
        this.duracionMinutos = duracion;
    }

    @Override
    public double calcularDescuento() { 
        return getPrecio() * 0.85;      
    }

    @Override
    public String toString() {
        return super.toString() + "\n-Duracion: " + duracionMinutos + " minutos";
    }

}
