package vision;

import java.util.ArrayList;
import java.util.Scanner;
import modelo.*;

public class main2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Astronauta> astronautas = new ArrayList<>();
        ArrayList<TrajeEspacial> trajes = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n===== MENÚ PRINCIPAL - SISTEMA TRAJES ESPACIALES =====");
            System.out.println("1. Registrar astronauta");
            System.out.println("2. Registrar traje espacial");
            System.out.println("3. Asignar traje a astronauta");
            System.out.println("4. Ver astronautas y trajes");
            System.out.println("5. Actualizar información de astronauta");
            System.out.println("6. Eliminar astronauta");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // 

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre del astronauta: ");
                    String nombre = sc.nextLine();
                    System.out.print("ID del astronauta: ");
                    String id = sc.nextLine();
                    System.out.print("Misión asignada: ");
                    String mision = sc.nextLine();

                    Astronauta nuevo = new Astronauta(nombre, id, mision);
                    astronautas.add(nuevo);
                    System.out.println(" Astronauta registrado exitosamente.");
                }

                case 2 -> {
                    System.out.print("Código del traje: ");
                    String codigo = sc.nextLine();
                    System.out.print("Nombre del traje: ");
                    String nombre = sc.nextLine();
                    System.out.print("Versión: ");
                    String version = sc.nextLine();
                    System.out.print("Peso (kg): ");
                    double peso = sc.nextDouble();

                    
                    SoporteVital soporte = new SoporteVital("SV-" + codigo, 98.0, 21.0, 1.0);

                    TrajeEspacial traje = new TrajeEmergencia(
                            codigo, nombre, version, peso,
                            null, null, null, null, null, soporte,
                            null, 0
                    );

                    trajes.add(traje);
                    System.out.println(" Traje registrado exitosamente.");
                }

                case 3 -> {
                    if (astronautas.isEmpty() || trajes.isEmpty()) {
                        System.out.println(" Primero debes registrar astronautas y trajes.");
                        break;
                    }

                    System.out.println("Seleccione el astronauta:");
                    for (int i = 0; i < astronautas.size(); i++) {
                        System.out.println((i + 1) + ". " + astronautas.get(i).getNombre());
                    }
                    int idxAstro = sc.nextInt() - 1;

                    System.out.println("Seleccione el traje:");
                    for (int i = 0; i < trajes.size(); i++) {
                        System.out.println((i + 1) + ". " + trajes.get(i).toString());
                    }
                    int idxTraje = sc.nextInt() - 1;

                    astronautas.get(idxAstro).asignarTraje(trajes.get(idxTraje));
                    System.out.println(" Traje asignado correctamente.");
                }

                case 4 -> {
                    System.out.println("=== Astronautas registrados ===");
                    for (Astronauta a : astronautas) {
                        System.out.println(a);
                    }
                }

                case 5 -> {
                    if (astronautas.isEmpty()) {
                        System.out.println(" No hay astronautas para actualizar.");
                        break;
                    }

                    System.out.println("Seleccione el astronauta a actualizar:");
                    for (int i = 0; i < astronautas.size(); i++) {
                        System.out.println((i + 1) + ". " + astronautas.get(i).getNombre());
                    }
                    int idx = sc.nextInt() - 1;
                    sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();
                    System.out.print("Nueva misión: ");
                    String nuevaMision = sc.nextLine();

                    astronautas.get(idx).setNombre(nuevoNombre);
                    astronautas.get(idx).setMision(nuevaMision);

                    System.out.println(" Astronauta actualizado con éxito.");
                }

                case 6 -> {
                    if (astronautas.isEmpty()) {
                        System.out.println(" No hay astronautas para eliminar.");
                        break;
                    }

                    System.out.println("Seleccione el astronauta a eliminar:");
                    for (int i = 0; i < astronautas.size(); i++) {
                        System.out.println((i + 1) + ". " + astronautas.get(i).getNombre());
                    }
                    int idx = sc.nextInt() - 1;
                    astronautas.remove(idx);

                    System.out.println(" Astronauta eliminado.");
                }

                case 0 -> System.out.println(" Saliendo del sistema...");

                default -> System.out.println(" Opción inválida, intenta de nuevo.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
