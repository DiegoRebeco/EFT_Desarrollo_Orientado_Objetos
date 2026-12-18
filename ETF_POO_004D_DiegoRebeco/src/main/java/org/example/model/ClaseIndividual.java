package org.example.model;

public class ClaseIndividual extends ClaseMarcial implements Validable,SalaPrivada {

    public static final String TIPO = "Clase Individual";
    private static final double COSTO_BASE = 25000;
    private static final double SUMA = 5000;

    private boolean prueba_ingreso;
    private boolean tieneSalaPrivada;

    public ClaseIndividual(String codigo, int duracion_meses, int meses_cursados, String arte_marcial) {
        super(codigo,duracion_meses,meses_cursados,arte_marcial);
        setPrueba_ingreso(prueba_ingreso);
        this.tieneSalaPrivada = false;
    }

    public boolean isPrueba_ingreso () {return prueba_ingreso; }

    public void setPrueba_ingreso(boolean prueba_ingreso) {
        this.prueba_ingreso = prueba_ingreso;
    }

    @Override
    public boolean SalaPrivada() {return tieneSalaPrivada;}

    public void asignarSala() {
        this.tieneSalaPrivada = true;
    }

    @Override
    public boolean esValida() {
        return prueba_ingreso;
    }

    @Override
    public void confirmarValidez() {this.prueba_ingreso = true;}

    @Override
    public double calcularCosto() {
        if (tieneSalaPrivada) {
            return COSTO_BASE + SUMA;
        }
        return COSTO_BASE;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }


}
