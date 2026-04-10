package vallegrande.sistemastareas.Controller;

import vallegrande.sistemastareas.Model.InMemoryTareaRepository;
import vallegrande.sistemastareas.Model.Tarea;

import java.util.List;

public class TareaController {

    private InMemoryTareaRepository repo = new InMemoryTareaRepository();


    public void agregar(String tarea, String estado) {
        repo.agregar(new Tarea(tarea, estado));
    }

    public List<Tarea> listar() {
        return repo.listar();
    }

    public void eliminar(int index) {
        repo.eliminar(index);
    }

    public void editar(int index, String Tarea, String estado) {
        repo.actualizar(index, new Tarea(Tarea, estado));
    }


}
