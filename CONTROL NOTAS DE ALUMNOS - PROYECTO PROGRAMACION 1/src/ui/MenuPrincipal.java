package ui;

import dao.AlumnoDAO;
import java.util.List;
import java.util.Scanner;
import model.Alumno;

public class MenuPrincipal {
    private static AlumnoDAO dao = new AlumnoDAO();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("\n********** CONTROL DE NOTAS **********");
        int opcion;
        do {
            mostrarMenu();
            opcion = leerInt("Seleccione una opción: ");
            switch (opcion) {
                case 1 -> ingresarAlumno();
                case 2 -> ingresarNota();
                case 3 -> eliminarAlumno();
                case 4 -> actualizarAlumno();
                case 5 -> buscarAlumno();
                case 6 -> obtenerPromedios();
                case 7 -> listarAlumnos();
                case 8 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción incorrecta.");
            }
        } while (opcion != 8);
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        System.out.println("1. Ingreso de Alumnos");
        System.out.println("2. Ingreso de Notas");
        System.out.println("3. Eliminar Alumnos");
        System.out.println("4. Actualizar datos y notas de alumnos");
        System.out.println("5. Busca de alumnos");
        System.out.println("6. Obtener Promedios");
        System.out.println("7. Listar Alumnos");
        System.out.println("8. Salir");
    }

    private static void ingresarAlumno() {
        System.out.println("\n********** INGRESO DE ALUMNO **********");
        String carnet = leerString("Carnet: ");
        String nombres = leerString("Nombres: ");
        String apellidos = leerString("Apellidos: ");
        String seccion = leerString("Sección (A, B , C): ").toUpperCase();
        if (!seccion.matches("[ABC]")) {
            System.out.println("Sección NO EXISTE.");
            return;
        }
        Alumno a = new Alumno(carnet, nombres, apellidos, seccion, null);
        if (dao.agregarAlumno(a)) {
            System.out.println(" Alumno agregado.");
        } else {
            System.out.println("Carnet duplicado o datos inválidos!!");
        }
    }

    private static void ingresarNota() {
        System.out.println("\n********** INGRESO DE NOTA **********");
        String carnet = leerString("Carnet: ");
        double nota = leerDouble("Nota (0-100): ");
        if (nota < 0 || nota > 100) {
            System.out.println("Nota fuera de rango.");
            return;
        }
        if (dao.ingresarNota(carnet, nota)) {
            System.out.println(" Nota registrada.");
        } else {
            System.out.println(" Alumno no encontrado.");
        }
    }

    private static void eliminarAlumno() {
        System.out.println("\n********** ELIMINAR ALUMNO **********");
        String carnet = leerString("Carnet: ");
        List<Alumno> encontrados = dao.buscarAlumnos(carnet);
        if (encontrados.isEmpty()) {
            System.out.println(" Alumno no existe.");
            return;
        }
        System.out.println("Alumno encontrado: " + encontrados.get(0));
        String confirm = leerString("¿Eliminar? (S/N): ");
        if (confirm.equalsIgnoreCase("S")) {
            if (dao.eliminarAlumno(carnet)) {
                System.out.println(" Eliminado.");
            } else {
                System.out.println(" Error al eliminar.");
            }
        } else {
            System.out.println("Cancelado.");
        }
    }

    private static void actualizarAlumno() {
        System.out.println("\n********** ACTUALIZAR ALUMNO **********");
        String carnet = leerString("Carnet: ");
        List<Alumno> encontrados = dao.buscarAlumnos(carnet);
        if (encontrados.isEmpty()) {
            System.out.println(" No existe.");
            return;
        }
        Alumno a = encontrados.get(0);
        System.out.println("Actual: " + a);
        String nom = leerString("Nuevos nombres (" + a.getNombres() + "): ");
        if (!nom.isBlank())
            a.setNombres(nom);
        String ape = leerString("Nuevos apellidos (" + a.getApellidos() + "): ");
        if (!ape.isBlank())
            a.setApellidos(ape);
        String sec = leerString("Nueva sección (" + a.getSeccion() + "): ");
        if (!sec.isBlank())
            a.setSeccion(sec.toUpperCase());
        String notaStr = leerString("Nueva nota (actual: " + (a.getNota() == null ? "sin nota" : a.getNota()) + "): ");
        if (!notaStr.isBlank()) {
            try {
                double nota = Double.parseDouble(notaStr);
                if (nota >= 0 && nota <= 100)
                    a.setNota(nota);
            } catch (NumberFormatException e) {
            }
        }
        if (dao.actualizarAlumno(a)) {
            System.out.println(" Actualizado.");
        } else {
            System.out.println(" Error.");
        }
    }

    private static void buscarAlumno() {
        System.out.println("\n********** BUSCAR ALUMNO **********");
        String criterio = leerString("Ingrese carnet, nombre o apellido: ");
        List<Alumno> resultados = dao.buscarAlumnos(criterio);
        if (resultados.isEmpty()) {
            System.out.println("No encontrados.");
        } else {
            resultados.forEach(System.out::println);
        }
    }

    private static void obtenerPromedios() {
        System.out.println("\n********** PROMEDIOS **********");
        for (String sec : new String[] { "A", "B", "C" }) {
            double prom = dao.getPromedioPorSeccion(sec);
            System.out.printf("Sección %s: %.2f%n", sec, prom);
        }
    }

    private static void listarAlumnos() {
        System.out.println("\n********** LISTAR ALUMNOS **********");
        String seccion = leerString("Sección (A, B o C): ").toUpperCase();
        if (!seccion.matches("[ABC]")) {
            System.out.println("Sección inválida.");
            return;
        }
        System.out.print("Ordenar por (carnet, nombre, apellidos, nota): ");
        String orden = sc.nextLine().trim();
        if (orden.isEmpty())
            orden = "carnet";
        List<Alumno> lista = dao.listarAlumnosPorSeccion(seccion, orden);
        if (lista.isEmpty()) {
            System.out.println("No hay alumnos en esa sección.");
        } else {
            System.out.printf("Alumnos sección %s (orden %s):\n", seccion, orden);
            lista.forEach(System.out::println);
        }
    }

    private static String leerString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

    private static int leerInt(String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            System.out.print("Número inválido. " + msg);
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }

    private static double leerDouble(String msg) {
        System.out.print(msg);
        while (!sc.hasNextDouble()) {
            System.out.print("Número inválido. " + msg);
            sc.next();
        }
        double val = sc.nextDouble();
        sc.nextLine();
        return val;
    }
}