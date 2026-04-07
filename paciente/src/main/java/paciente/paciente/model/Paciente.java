package paciente.paciente.model;
public class Paciente {

    private Integer identificacion;
    private String nombre;
    private Integer edad;
    private String diagnostico;
    private Boolean atendido;

    public Paciente() {}

    public Paciente(Integer identificacion, String nombre, Integer edad, String diagnostico, Boolean atendido) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.edad = edad;
        this.diagnostico = diagnostico;
        this.atendido = atendido;
    }

    public Integer getIdentificacion() { return identificacion; }
    public String getNombre() { return nombre; }
    public Integer getEdad() { return edad; }
    public String getDiagnostico() { return diagnostico; }
    public Boolean getAtendido() { return atendido; }

    public void setIdentificacion(Integer identificacion) { this.identificacion = identificacion; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEdad(Integer edad) { this.edad = edad; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }
    public void setAtendido(Boolean atendido) { this.atendido = atendido; }
}