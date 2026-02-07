package com.example.primeralgoritmos;

import java.util.ArrayList;
import java.util.List;

// Instrumentos de acurdo a la condicion y si estan validados
public class Instrumento {
    private int clave;
    private String nombre;
    private String tipo;           // "identificar" o "manejar"
    private String condicion;      // "ansiedad", "estrés", "ambos"
    private ArrayList<String> autores;  // Puede tener varios autores
    private boolean tieneValidez;
    private boolean tieneConfiabilidad;
    private String citaEvaluacion;
    private String forma;          // "escala", "cuestionario", "test"

    public Instrumento(int clave, String nombre, String tipo, String condicion,
                       ArrayList<String> autores, boolean tieneValidez,
                       boolean tieneConfiabilidad, String citaEvaluacion, String forma) {
        this.clave = clave;
        this.nombre = nombre;
        this.tipo = tipo;
        this.condicion = condicion;
        this.autores = autores;
        this.tieneValidez = tieneValidez;
        this.tieneConfiabilidad = tieneConfiabilidad;
        this.citaEvaluacion = citaEvaluacion;
        this.forma = forma;
    }

    public int getClave() { return clave; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public String getCondicion() { return condicion; }
    public ArrayList<String> getAutores() { return autores; }
    public String getPrimerAutor() {
        return autores != null && !autores.isEmpty() ? autores.get(0) : "Sin autor";
    }
    public boolean getTieneValidez() { return tieneValidez; }
    public boolean getTieneConfiabilidad() { return tieneConfiabilidad; }
    public String getCitaEvaluacion() { return citaEvaluacion; }
    public String getForma() { return forma; }

    // formato CSV
    public String toCSV() {
        String autoresStr = String.join(";", autores);
        return clave + "," + nombre + "," + tipo + "," + condicion + "," +
                autoresStr + "," + tieneValidez + "," + tieneConfiabilidad + "," +
                citaEvaluacion + "," + forma;
    }

    @Override
    public String toString() {
        return clave + " - " + nombre + " (" + forma + ") - " +
                "Tipo: " + tipo + ", Condición: " + condicion +
                ", Autores: " + String.join(", ", autores);
    }
}