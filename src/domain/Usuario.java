package domain;

public abstract class Usuario {
    private int id;
    private String nombre;
    private String apellido;
    private static int contador = 1;



    public Usuario(String nombre, String apellido){
        this.id = contador++;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }


    public String getApellido() {
        return apellido;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    @Override
    public String toString() {    
        return "Usuario"+"\n-Id: "+ id +"\n-Nombre: "+ nombre +"\n-Apellido: "+ apellido;
    }


}
