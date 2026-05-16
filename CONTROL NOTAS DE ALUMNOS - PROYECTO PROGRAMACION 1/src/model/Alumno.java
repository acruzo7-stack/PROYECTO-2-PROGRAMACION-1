package model;

public class Alumno {
    private int id;
    private String carnet;
    private String nombres;
    private String apellidos;
    private String seccion;
    private Double nota;

    public Alumno() {
    }

    public Alumno(String carnet, String nombres, String apellidos, String seccion, Double nota) {
        this.carnet = carnet;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.seccion = seccion;
        this.nota = nota;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return String.format("Carnet: %s | %s %s | Sección: %s | Nota: %s",
                carnet, nombres, apellidos, seccion, (nota == null ? "Sin nota" : nota));
    }
}