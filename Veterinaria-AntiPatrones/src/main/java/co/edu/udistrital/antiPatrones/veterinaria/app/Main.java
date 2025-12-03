package co.edu.udistrital.antiPatrones.veterinaria.app;

import co.edu.udistrital.antiPatrones.veterinaria.model.Animal;
import co.edu.udistrital.antiPatrones.veterinaria.model.Perro;
import co.edu.udistrital.antiPatrones.veterinaria.service.Veterinaria;

import java.util.Scanner;

/**
 * Punto de entrada de la aplicación por consola.
 *
 * <p>Aquí se concentra toda la lógica de entrada/salida (Scanner y System.out),
 * evitando el antipatrón de mezclar UI con el modelo de dominio.
 * </p>
 *
 * <p>También se ilustra el uso de los paquetes:
 * <ul>
 *   <li>{@code veterinaria.model}: contiene las clases de dominio (Animal, Perro).</li>
 *   <li>{@code veterinaria.service}: contiene la lógica de negocio (Veterinaria).</li>
 *   <li>{@code veterinaria.app}: contiene la capa de aplicación (Main) y la interacción con el usuario.</li>
 * </ul>
 * Esta separación facilita el mantenimiento, la lectura del código y futuras extensiones
 * (por ejemplo, cambiar la interfaz de consola por una interfaz gráfica o una API web).
 * </p>
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Sistema de Veterinaria ===");
        System.out.print("Nombre de la veterinaria: ");
        String nombreVet = scanner.nextLine();

        Veterinaria veterinaria = new Veterinaria(nombreVet);

        System.out.print("Cuantos perros desea registrar? ");
        int cantidad = leerEnteroPositivo(scanner);

        for (int i = 1; i <= cantidad; i++) {
            System.out.println("\nRegistro del perro " + i + ":");
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Color del pelaje: ");
            String color = scanner.nextLine();

            System.out.print("Comida favorita: ");
            String comida = scanner.nextLine();

            Perro perro = new Perro(nombre, color, comida);

            // Preguntar padecimiento inicial
            System.out.println("Seleccione padecimiento inicial:");
            System.out.println("1. Sano");
            System.out.println("2. Gripe");
            System.out.println("3. Fractura");
            System.out.println("4. Infeccion");
            System.out.println("5. Otro");
            System.out.print("Opcion: ");
            int opcion = leerEnteroPositivo(scanner);

            Animal.Padecimiento padecimiento;
            switch (opcion) {
                case 2:
                    padecimiento = Animal.Padecimiento.GRIPE;
                    break;
                case 3:
                    padecimiento = Animal.Padecimiento.FRACTURA;
                    break;
                case 4:
                    padecimiento = Animal.Padecimiento.INFECCION;
                    break;
                case 5:
                    padecimiento = Animal.Padecimiento.OTRO;
                    break;
                case 1:
                default:
                    padecimiento = Animal.Padecimiento.SANO;
                    break;
            }
            perro.setPadecimiento(padecimiento);

            veterinaria.agregarAnimal(perro);
        }

        System.out.println("\n=== Animales registrados ===");
        veterinaria.mostrarAnimales();

        System.out.println("\n=== Tratando animales ===");
        veterinaria.tratarAnimales();

        System.out.println("\n=== Estado despues del tratamiento ===");
        veterinaria.mostrarAnimales();

        scanner.close();
    }

    /**
     * Lee un entero positivo desde consola, manejando entradas inválidas.
     *
     * @param scanner scanner a utilizar
     * @return número entero positivo
     */
    private static int leerEnteroPositivo(Scanner scanner) {
        while (true) {
            try {
                String linea = scanner.nextLine();
                int valor = Integer.parseInt(linea);
                if (valor > 0) {
                    return valor;
                }
                System.out.print("Por favor ingrese un numero entero positivo: ");
            } catch (NumberFormatException e) {
                System.out.print("Entrada invalida. Ingrese un numero entero positivo: ");
            }
        }
    }
}
