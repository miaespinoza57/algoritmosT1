package com.example.primeralgoritmos;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Coleccion {

    private ArrayList<Instrumento> instrumentos;
    private int siguienteClave;

    public Coleccion() {
        this.instrumentos = new ArrayList<>();
        this.siguienteClave = 1;
    }

    public void agregarInstrumento(Instrumento instrumento) {
        instrumentos.add(instrumento);
    }

    public ArrayList<Instrumento> buscarPorAutor(String autor) {
        return instrumentos.stream()
                .filter(i -> i.getAutores().stream()
                        .anyMatch(a -> a.equalsIgnoreCase(autor)))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Instrumento> buscarPorTipo(String tipo) {
        return instrumentos.stream()
                .filter(i -> i.getTipo().equalsIgnoreCase(tipo))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Instrumento> buscarPorForma(String forma) {
        return instrumentos.stream()
                .filter(i -> i.getForma().equalsIgnoreCase(forma))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Instrumento> buscarPorCondicion(String condicion) {
        return instrumentos.stream()
                .filter(i -> i.getCondicion().equalsIgnoreCase(condicion))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Instrumento> buscarPorEvaluacion() {
        return instrumentos.stream()
                .filter(i -> i.getTieneValidez() && i.getTieneConfiabilidad())
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Instrumento> ordenarPorClave() {
        return instrumentos.stream()
                .sorted(Comparator.comparingInt(Instrumento::getClave))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Instrumento> ordenarPorPrimerAutor() {
        return instrumentos.stream()
                .sorted(Comparator.comparing(Instrumento::getPrimerAutor))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public boolean eliminarPorClave(int clave) {
        return instrumentos.removeIf(i -> i.getClave() == clave);
    }
    public int generarClave() {
        return siguienteClave++;
    }

    public void mostrarTodos() {
        if (instrumentos.isEmpty()) {
            System.out.println("No hay instrumentos registrados.");
        } else {
            instrumentos.forEach(System.out::println);
        }
    }

    public ArrayList<Instrumento> buscarPorCondicionYEvaluacion(String condicion) {
        return instrumentos.stream()
                .filter(i -> i.getCondicion().equalsIgnoreCase(condicion))
                .filter(i -> i.getTieneValidez() && i.getTieneConfiabilidad())
                .collect(Collectors.toCollection(ArrayList::new));
    }
    public void guardarEnArchivo(String nombreArchivo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            for (Instrumento i : instrumentos) {
                writer.println(i.toCSV());
            }
            System.out.println("Datos guardados en: " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("Error al guardar: " + e.getMessage());
        }
    }

    public void cargarDesdeArchivo(String nombreArchivo) {
        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(",", -1);

                if (partes.length >= 9) {
                    int clave = Integer.parseInt(partes[0]);
                    String nombre = partes[1];
                    String tipo = partes[2];
                    String condicion = partes[3];

                    ArrayList<String> autores =
                            new ArrayList<>(Arrays.asList(partes[4].split(";")));

                    boolean validez = Boolean.parseBoolean(partes[5]);
                    boolean confiabilidad = Boolean.parseBoolean(partes[6]);
                    String cita = partes[7];
                    String forma = partes[8];

                    Instrumento inst = new Instrumento(
                            clave, nombre, tipo, condicion,
                            autores, validez, confiabilidad, cita, forma
                    );

                    instrumentos.add(inst);

                    if (clave >= siguienteClave) {
                        siguienteClave = clave + 1;
                    }
                }
            }
            System.out.println("Datos cargados desde: " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("Error al cargar: " + e.getMessage());
        }
    }
}
