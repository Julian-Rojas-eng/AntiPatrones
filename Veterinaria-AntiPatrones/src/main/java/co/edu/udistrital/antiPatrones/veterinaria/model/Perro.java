package co.edu.udistrital.antiPatrones.veterinaria.model;

/**
 * Representa un perro dentro de la veterinaria.
 *
 * <p>Correcciones respecto al código original:
 * <ul>
 *   <li>Se quita la lectura desde consola dentro de la clase. Ahora los datos del perro
 *       se reciben por constructor, y la capa de aplicación es la que se encarga de pedir
 *       la información al usuario.</li>
 *   <li>El tratamiento no usa null para limpiar el padecimiento, sino el valor SANO.</li>
 * </ul>
 * </p>
 */
public class Perro extends Animal {

    /**
     * Crea un nuevo perro con los datos indicados.
     *
     * @param nombre         nombre del perro
     * @param colorPelaje    color del pelaje
     * @param comidaFavorita comida favorita
     */
    public Perro(String nombre, String colorPelaje, String comidaFavorita) {
        super(nombre, colorPelaje, comidaFavorita);
    }

    @Override
    public void tratarAnimal() {
        switch (getPadecimiento()) {
            case GRIPE:
                System.out.println("Tratando la gripe del perro " + getNombre()
                        + " con medicamentos y reposo.");
                break;
            case FRACTURA:
                System.out.println("Tratando la fractura del perro " + getNombre()
                        + " con inmovilizacion y control veterinario.");
                break;
            case INFECCION:
                System.out.println("Tratando la infeccion del perro " + getNombre()
                        + " con antibioticos recetados.");
                break;
            case OTRO:
                System.out.println("Aplicando tratamiento general al perro " + getNombre() + ".");
                break;
            case SANO:
                System.out.println("El perro " + getNombre() + " esta sano, no requiere tratamiento.");
                break;
            default:
                // Este caso no debería ocurrir si se maneja bien el enum
                System.out.println("Estado desconocido del perro " + getNombre() + ".");
        }

        // Después del tratamiento, el perro queda sano
        setPadecimiento(Padecimiento.SANO);
    }
}
