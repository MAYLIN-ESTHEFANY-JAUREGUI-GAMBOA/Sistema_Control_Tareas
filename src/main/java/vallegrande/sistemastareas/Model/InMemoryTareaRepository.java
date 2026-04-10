package vallegrande.sistemastareas.Model;

import java.util.ArrayList;
import java.util.List;

public class InMemoryTareaRepository {

    private List<Tarea> lista = new ArrayList<>();

    public void agregar(Tarea tarea) {
        lista.add(tarea);
    }

    public List<Tarea> listar() {
        return lista;
    }

    public void eliminar(int index) {
        lista.remove(index);
    }

    public void actualizar(int index, Tarea tarea) {
        lista.set(index, tarea);
    }
}
