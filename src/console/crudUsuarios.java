package console;

import java.util.ArrayList;


import domain.Usuario;
import domain.Persona;


public class crudUsuarios extends crudConsola<Usuario> {

    private final ArrayList<Usuario> usuarios;

    public crudUsuarios(ArrayList<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    @Override
    public void crear() {
        String nombre = leerString("Ingrese el nombre del nuevo usuario");
        String apellido = leerString("Ingrese el apellido del nuevo usuario");
        Persona nuevoUsuario = new Persona(nombre, apellido);
        usuarios.add(nuevoUsuario);
        System.out.println("Usuario creado exitosamente: " + nuevoUsuario.getNombre() + " " + nuevoUsuario.getApellido());
    }

    @Override
    public void listar() {
        System.out.println("Listado de Usuarios:");
        if(usuarios.isEmpty()){
            System.out.println("No hay usuarios disponibles.");
            return;
        }
        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }

    @Override
    public void actualizar() {
        listarUsuariosPorId();
        int idUsuario = leerEntero("Ingrese el ID del usuario a actualizar: ");
        Usuario usuarioSeleccionado = usuarios.stream()
                .filter(user -> user.getId() == idUsuario)
                .findFirst()
                .orElse(null);
        if(usuarioSeleccionado != null){
            String nuevoNombre = leerString("Ingrese el nuevo nombre para el usuario (actual: "+ usuarioSeleccionado.getNombre() + "): ");
            String nuevoApellido = leerString("Ingrese el nuevo apellido para el usuario (actual: "+ usuarioSeleccionado.getApellido() + "): ");
            usuarioSeleccionado.setNombre(nuevoNombre);
            usuarioSeleccionado.setApellido(nuevoApellido);
            System.out.println("Usuario actualizado exitosamente.");
        } else {
            System.out.println("Usuario no encontrado. Actualizacion fallida.");
        }

    }

    @Override
    public void eliminar() {
        listarUsuariosPorId();
        int idUsuario = leerEntero("Ingrese el ID del usuario a eliminar: ");
        boolean eliminado = usuarios.removeIf(user -> user.getId() == idUsuario);
        System.out.println(eliminado ? "Usuario eliminado exitosamente." : "Usuario no encontrado. Eliminacion fallida.");
    }

    public void listarUsuariosPorId(){
        System.out.println("Listado de Usuarios por ID:");
        if(usuarios.isEmpty()){
            System.out.println("No hay categorias disponibles.");
            return;
        }
        for (Usuario user : usuarios) {
           System.out.println(user.getId() + ". " + user.getNombre() + " " + user.getApellido());
        }
    }
}
