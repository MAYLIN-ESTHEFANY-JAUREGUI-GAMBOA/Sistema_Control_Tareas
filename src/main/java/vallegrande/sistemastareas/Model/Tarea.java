package vallegrande.sistemastareas.Model;

public class Tarea {
    private String tarea;
    private String estado;

    public Tarea(String tarea, String estado) {
        this.tarea = tarea;
        this.estado = estado;
    }
    public String getTarea() { return tarea; }
    public void setTarea(String tarea) { this.tarea = tarea; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

}
