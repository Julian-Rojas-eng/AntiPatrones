package co.edu.udistrital.antiPatrones.veterinaria.service;

import co.edu.udistrital.antiPatrones.veterinaria.model.Animal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa una veterinaria que administra un conjunto de animales.
 *
 * <p>Correcciones de antipatrones:
 * <ul>
 *   <li>Se reemplaza el arreglo de tamaño fijo por una {@link java.util.List},
 *       permitiendo agregar animales de forma dinámica.</li>
 *   <li>Se encapsulan los atributos y se expone solo lo necesario
 *       mediante métodos como {@link #agregarAnimal(Animal)}.</li>
 * </ul>
 * </p>
 */
public class Veterinaria {

    private final String nombre;
    private final List<Animal> animales;

    /**
     * Crea una veterinaria sin animales iniciales.
     *
     * @param nombre nombre de la veterinaria
     */
    public Veterinaria(String nombre) {
        this.nombre = nombre;
        this.animales = new ArrayList<>();
    }

    /**
     * Agrega un animal a la veterinaria.
     *
     * @param animal animal a registrar
     */
    public void agregarAnimal(Animal animal) {
        animales.add(animal);
    }

    /**
     * Devuelve una vista inmodificable de la lista de animales.
     *
     * @return lista de animales
     */
    public List<Animal> getAnimales() {
        return Collections.unmodifiableList(animales);
    }

    /**
     * Muestra un resumen de los animales registrados.
     */
    public void mostrarAnimales() {
        System.out.println("=== Veterinaria: " + nombre + " ===");
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }

        for (Animal animal : animales) {
            System.out.println("- " + animal.getNombre()
                    + " | Pelaje: " + animal.getColorPelaje()
                    + " | Comida favorita: " + animal.getComidaFavorita()
                    + " | Padecimiento: " + animal.getPadecimiento());
        }
    }

    /**
     * Aplica el tratamiento a todos los animales registrados.
     */
    public void tratarAnimales() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales para tratar.");
            return;
        }

        System.out.println("Aplicando tratamiento a todos los animales...");
        for (Animal animal : animales) {
            animal.tratarAnimal();
        }
    }
}

