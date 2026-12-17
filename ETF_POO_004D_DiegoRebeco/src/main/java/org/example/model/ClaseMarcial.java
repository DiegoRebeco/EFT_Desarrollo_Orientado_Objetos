package org.example.model;

public abstract class ClaseMarcial {

    private int id;
    private String codigo;
    private int duracion_meses;
    private int meses_cursados;
    private String arte_marcial;
    private String estado;

    public ClaseMarcial(String codigo, int duracion_meses, int meses_cursados, String arte_marcial) {
        setCodigo(codigo);
        setDuracionMeses(duracion_meses);
        setMesesCursados(meses_cursados);
        setArteMarcial(arte_marcial);

    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setCodigo(String codigo) {
        if (codigo.isBlank()){
            throw new IllegalArgumentException("El código no puede estar en blanco");
        }
        this.codigo = codigo;
    }

    public String getCodigo() {return codigo;}

    public void setDuracionMeses(int duracion_meses) {
        if (duracion_meses < 2 || duracion_meses > 6) {
            throw new IllegalArgumentException("La duracion no puede ser menor a 2 ni mayor a 6.");
        }
        this.duracion_meses = duracion_meses;
    }

    public int getDuracionMeses() {return duracion_meses;}

    public void setMesesCursados(int meses_cursados) {
        if (meses_cursados < 2 || meses_cursados > 6) {
            throw new IllegalArgumentException("Los meses cursados no pueden ser menor a 2 ni mayor a 6.");
        }
        this.meses_cursados = meses_cursados;
    }

    public int getMesesCursados() {return meses_cursados;}

    public void setArteMarcial(String arte_marcial) {
        if (arte_marcial.isBlank()) {
            throw new IllegalArgumentException("El arte marcial no puede estar en blanco");
        }
        this.arte_marcial = arte_marcial.trim();
    }

    public String getArteMarcial() {return arte_marcial;}

    private void setEstado(String estado) {
        if (meses_cursados <= 2) {
            estado = "Inscripción";
        } else if (meses_cursados <= 5) {
            estado = "En curso";
        } else {
            estado = "Graduación";
        }
        this.estado = estado;
    }

    public String getEstado() {return estado;}

    public abstract double calcularCosto();


    public abstract String getTipo();
}
