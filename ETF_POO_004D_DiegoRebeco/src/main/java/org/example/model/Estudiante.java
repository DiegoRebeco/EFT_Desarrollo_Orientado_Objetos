package org.example.model;

public class Estudiante {

    private int id;
    private String rut;
    private String nombre;
    private String apellido;
    private int edad;
    private String cinturon;
    private int experiencia_anios;
    private int cantclase;

    private static final int COSTO_EST = 20000;
    private static final double REDUCCION = 0.1;

    public Estudiante(String rut, String nombre, String apellido, int edad, String cinturon, int experiencia_anios) {
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        setEdad(edad);
        setCinturon(cinturon);
        setExperiencia(experiencia_anios);
    }

    public static int setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        return id;
    }

    private void setRut(String rut) {
        if (rut.isBlank()) {
            throw new IllegalArgumentException("El rut no puede estar en blanco");
        }
        this.rut = rut;
    }

    private void setNombre(String nombre) {
        if (nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar en blanco");
        }
        this.nombre = nombre;
    }

    private void setApellido(String apellido) {
        if (apellido.isBlank()) {
            throw new IllegalArgumentException("El apellido no puede estar en blanco");
        }
        this.apellido = apellido;
    }

    private void setEdad(int edad) {
        if (edad < 20 || edad > 25) {
            throw new IllegalArgumentException("El rango de edad debe ser entre 20 y 25");
        }
        this.edad = edad;
    }

    private void setCinturon(String cinturon) {
        if (cinturon.isBlank()) {
            throw new IllegalArgumentException("Debe seleccionar una opción");
        }
        this.cinturon = cinturon;
    }

    private void setExperiencia(int experiencia_anios) {
        if (experiencia_anios < 0 ||experiencia_anios > 5) {
            throw new IllegalArgumentException("El estudiante ya tiene una experiencia superior a 5 años");
        }
        this.experiencia_anios = experiencia_anios;
    }

    private void setCantclase(int cantclase) {
        if (cantclase < 1) {
            throw new IllegalArgumentException("El estudiante debe tener al menos 1 clase");
        }
        this.cantclase = cantclase;
    }

    public int getCantclase() {return cantclase;}

    public String getRut() {return rut;}

    public String getNombre() {return nombre;}

    public String getApellido() {return apellido;}

    public int getEdad() {return edad;}

    public String getCinturon() {return cinturon;}

    public int getExperiencia() {return experiencia_anios;}

    public double calcular() {
        if (cantclase > 3) {
            return COSTO_EST - COSTO_EST * REDUCCION;
        }
        return COSTO_EST;
    }

}
