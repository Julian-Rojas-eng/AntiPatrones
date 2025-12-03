package co.edu.udistrital.antiPatrones.veterinaria.model;


import java.util.Objects;

/**
 * Clase base abstracta para representar un animal en la veterinaria.
 *
 * <p>Principales correcciones de antipatrones:
 * <ul>
 *   <li>Se elimina el uso de Scanner y System.out dentro del modelo.
 *       La entrada/salida de datos se delega a la capa de aplicación (paquete app),
 *       respetando el principio de responsabilidad única (SRP).</li>
 *   <li>Se evita usar null como estado de padecimiento, usando en su lugar el valor SANO
 *       del enum {@link Padecimiento}.</li>
 * </ul>
 * </p>
 */
public abstract class Animal {

    /**
     * Posibles padecimientos del animal.
     * Se incluye SANO para evitar usar null como estado.
     */
    public enum Padecimiento {
        SANO,
        GRIPE,
        FRACTURA,
        INFECCION,
        OTRO
    }

    private final String nombre;
    private final String colorPelaje;
    private final String comidaFavorita;
    private Padecimiento padecimiento;

    /**
     * Crea un animal con los datos básicos y lo deja inicialmente sano.
     *
     * @param nombre         nombre del animal
     * @param colorPelaje    color del pelaje
     * @param comidaFavorita comida favorita del animal
     */
    protected Animal(String nombre, String colorPelaje, String comidaFavorita) {
        this.nombre = Objects.requireNonNull(nombre, "El nombre no puede ser nulo");
        this.colorPelaje = Objects.requireNonNull(colorPelaje, "El color de pelaje no puede ser nulo");
        this.comidaFavorita = Objects.requireNonNull(comidaFavorita, "La comida favorita no puede ser nula");
        this.padecimiento = Padecimiento.SANO;
    }

    public String getNombre() {
        return nombre;
    }

    public String getColorPelaje() {
        return colorPelaje;
    }

    public String getComidaFavorita() {
        return comidaFavorita;
    }

    public Padecimiento getPadecimiento() {
        return padecimiento;
    }

    public void setPadecimiento(Padecimiento padecimiento) {
        this.padecimiento = Objects.requireNonNull(padecimiento, "El padecimiento no puede ser nulo");
    }

    /**
     * Aplica el tratamiento correspondiente al animal según su padecimiento.
     * La implementación concreta se delega a las subclases.
     */
    public abstract void tratarAnimal();
}

