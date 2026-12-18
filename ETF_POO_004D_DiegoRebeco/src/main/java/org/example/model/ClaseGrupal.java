package org.example.model;

public class ClaseGrupal extends ClaseMarcial implements Validable {

    public static final String TIPO = "Clase Grupal";
    private static final double COSTO_BASE = 20000;
    private static final double RESTA = 5000;

    private int integrantes;
    private int duracion_sparring;

    public ClaseGrupal(String codigo, int duracion_meses, int meses_cursados, String arte_marcial,  int integrantes, int duracion_sparring) {
        super(codigo,duracion_meses,meses_cursados,arte_marcial);
        setIntegrantes(integrantes);
        setDuracion_sparring(duracion_sparring);
    }

    public void setIntegrantes(int integrantes) {
        if (integrantes < 2 || integrantes > 8) {
            throw new IllegalArgumentException("Solo puede ser entre 2 a 5 puertas");
        }
        this.integrantes = integrantes;
    }

    public int getIntegrantes() {
        return integrantes;
    }

    public void setDuracion_sparring(int duracion_sparring) {
        if (duracion_sparring < 1 || duracion_sparring > 3) {
            throw new IllegalArgumentException("El sparring debe durar por lo menos 1 minuto y no puede durar más de 3 minutos");
        }

        this.duracion_sparring = duracion_sparring;
    }

    public int getDuracion_sparring() {return duracion_sparring;}

    @Override
    public boolean esValida() {
        return integrantes >= 2;
    }

    @Override
    public void confirmarValidez() {
    }

    @Override
    public double calcularCosto() {
        if (integrantes < 4) {
            return COSTO_BASE - RESTA;
        }
        return COSTO_BASE;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }


}
