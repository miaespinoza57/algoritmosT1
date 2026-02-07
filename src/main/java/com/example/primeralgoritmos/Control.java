package com.example.primeralgoritmos;

import java.util.*;

public class Control {

    private static Scanner teclado = new Scanner(System.in);
    private static Coleccion coleccion = new Coleccion();
    private static final String ARCHIVO = "instrumentos.csv";

    public static void main(String[] args) {

        coleccion.cargarDesdeArchivo(ARCHIVO);

        int op;
        do {
            mostrarMenu();
            System.out.print("\nElige una opción: ");
            op = teclado.nextInt();
            teclado.nextLine();

            switch (op) {
                case 0 :
                    ingresarInstrumento();
                    break;
                case 1 :
                    buscarPorAutor();
                    break;
                case 2 :
                    buscarPorForma();
                    break;
                case 3 :
                    buscarPorTipo();
                    break;
                case 4 :
                    buscarPorCondicion();
                    break;
                case 5 :
                    buscarPorEvaluacion();
                    break;
                case 6 :
                    coleccion.ordenarPorClave();
                    break;
                case 7 :
                    ordenarPorAutor();
                    break;
                case 8 :
                    eliminarInstrumento();
                    break;
                case 9 :
                    mostrarTodos();
                    break;
                case 10 :
                    condicionEvaluada();
                    break;
                case 11 :
                    coleccion.guardarEnArchivo(ARCHIVO);
                    System.out.println("Saliendo del sistema...");
                    break;
                default :
                    System.out.println("Opción inválida");
            }

        } while (op != 11);

        teclado.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA SALUD MENTAL INTEGRAL ===");
        System.out.println("0.- Ingresar instrumento");
        System.out.println("1.- Buscar por autor");
        System.out.println("2.- Buscar por forma");
        System.out.println("3.- Buscar por tipo");
        System.out.println("4.- Buscar por condicion");
        System.out.println("5.- Buscar por evaluacion");
        System.out.println("6.- Ordenar por clave");
        System.out.println("7.- Ordenar por primer autor");
        System.out.println("8.- Eliminar instrumento");
        System.out.println("9.- Mostrar todos");
        System.out.println("10.- Buscar condicion evaluada");
        System.out.println("11.- Guardar y salir");
    }

    private static void ingresarInstrumento() {
        int clave = coleccion.generarClave();
        System.out.println("Clave asignada: " + clave);
        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("Tipo: ");
        String tipo = teclado.nextLine();
        System.out.print("Condicion: ");
        String condicion = teclado.nextLine();
        System.out.print("Autores (separados por coma): ");
        ArrayList<String> autores =
                new ArrayList<>(Arrays.asList(teclado.nextLine().split(",")));

        System.out.print("¿Validez? (true/false): ");
        boolean validez = teclado.nextBoolean();
        System.out.print("¿Confiabilidad? (true/false): ");
        boolean confiabilidad = teclado.nextBoolean();
        teclado.nextLine();
        System.out.print("Cita: ");
        String cita = teclado.nextLine();
        System.out.print("Forma: ");
        String forma = teclado.nextLine();
        Instrumento nuevo = new Instrumento(
                clave, nombre, tipo, condicion,
                autores, validez, confiabilidad, cita, forma
        );
        coleccion.agregarInstrumento(nuevo);
        coleccion.guardarEnArchivo(ARCHIVO);
        System.out.println("Instrumento registrado.");
    }
    private static void buscarPorAutor() {
        System.out.print("Autor: ");
        ArrayList<Instrumento> autor = coleccion.buscarPorAutor(teclado.nextLine());
        mostrarResultados(autor);
    }
    private static void buscarPorForma() {
        System.out.print("Forma: ");
        ArrayList<Instrumento> forma = coleccion.buscarPorForma(teclado.nextLine());
        mostrarResultados(forma);
    }
    private static void buscarPorTipo() {
        System.out.print("Tipo: ");
        ArrayList<Instrumento> tipo = coleccion.buscarPorTipo(teclado.nextLine());
        mostrarResultados(tipo);
    }
    private static void buscarPorCondicion() {
        System.out.print("Condición: ");
        ArrayList<Instrumento> cond = coleccion.buscarPorCondicion(teclado.nextLine());
        mostrarResultados(cond);
    }
    private static void buscarPorEvaluacion() {
        mostrarResultados(coleccion.buscarPorEvaluacion());
    }
    private static void ordenarPorClave() {
        mostrarResultados(coleccion.ordenarPorClave());
    }
    private static void ordenarPorAutor() {
        mostrarResultados(coleccion.ordenarPorPrimerAutor());
    }
    private static void eliminarInstrumento() {
        System.out.print("Clave: ");
        int clave = teclado.nextInt();
        teclado.nextLine();
        System.out.println(
                coleccion.eliminarPorClave(clave)
                        ? "Eliminado."
                        : "No encontrado."
        );
    }

    private static void mostrarTodos() {
        coleccion.mostrarTodos();
    }
    private static void condicionEvaluada() {
        System.out.print("Condicion: ");
        ArrayList<Instrumento> cond =
                coleccion.buscarPorCondicionYEvaluacion(teclado.nextLine());
        mostrarResultados(cond);
    }
    private static void mostrarResultados(ArrayList<Instrumento> resultados) {
        if (resultados.isEmpty()) {
            System.out.println("Sin resultados.");
        } else {
            resultados.forEach(System.out::println);
        }
    }
}
