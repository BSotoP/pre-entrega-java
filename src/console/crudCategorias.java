package console;
import java.util.ArrayList;
import domain.Categoria;

public class crudCategorias extends crudConsola<Categoria>{
    private final ArrayList<Categoria> categorias;
    public crudCategorias(ArrayList<Categoria> categorias) {
        this.categorias = categorias;
    }




    @Override
    public void crear() {
        String nombre = leerString("Ingrese el nombre de la nueva categoria");
        Categoria nuevaCategoria = new Categoria(nombre);
        categorias.add(nuevaCategoria);
        System.out.println("Categoria creada exitosamente: " + nuevaCategoria.getNombre());
    }
    @Override
    public void listar() {
        System.out.println("Listado de Categorias:");
        if(categorias.isEmpty()){
            System.out.println("No hay categorias disponibles.");
            return;
        }
        for (Categoria categoria : categorias) {
            System.out.println(categoria);
        }
    }
    @Override
    public void actualizar() {
        listarCategoriasPorId();
        int idCategoria = leerEntero("Ingrese el ID de la categoria a actualizar: ");
        Categoria categoriaSeleccionada = null;

        for(Categoria cat : categorias){
            if(cat.getId() == idCategoria){
                categoriaSeleccionada = cat;
                break;
            }
        }
        if(categoriaSeleccionada != null){
            String nuevoNombre = leerString("Ingrese el nuevo nombre para la categoria (actual: " + categoriaSeleccionada.getNombre() + "): ");
            categoriaSeleccionada.setNombre(nuevoNombre);
            System.out.println("Categoria actualizada exitosamente.");
        } else {
            System.out.println("Categoria no encontrada. Actualizacion fallida.");
        }
    }
    @Override
    public void eliminar() {
        listarCategoriasPorId();
        int idCategoria = leerEntero("Ingrese el ID de la categoria a eliminar: ");
        boolean eliminado = categorias.removeIf(cat -> cat.getId() == idCategoria);
        System.out.println(eliminado ? "Categoria eliminada exitosamente." : "Categoria no encontrada. Eliminacion fallida.");

    }




    public void listarCategoriasPorId(){
        System.out.println("Listado de Categorias por ID:");
        if(categorias.isEmpty()){
            System.out.println("No hay categorias disponibles.");
            return;
        }
        for (Categoria categoria : categorias) {
           System.out.println(categoria.getId() + ". " + categoria.getNombre());
        }
    }
}
