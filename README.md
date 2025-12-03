Corrección de antipatrones en el sistema de Veterinaria

1. Organización en paquetes

El proyecto se organizó en tres paquetes:

- veterinaria.model
  Contiene las clases de dominio: Animal y Perro. Estas clases representan los
  datos y la lógica propia de los animales.

- veterinaria.service
  Contiene la clase Veterinaria, que agrupa y administra a los animales
  (agregar, tratar, mostrar). Aquí se concentra la lógica de negocio de la
  veterinaria.

- veterinaria.app
  Contiene la clase Main, que es el punto de entrada de la aplicación y maneja
  toda la interacción con el usuario (lectura por consola y mensajes).

Esta separación en paquetes ayuda a aplicar el principio de separación de
responsabilidades y hace que el código sea más fácil de entender, probar y
extender (por ejemplo, si en el futuro se quiere cambiar la consola por una
interfaz gráfica o una aplicación web).

2. Antipatrones corregidos

a) Lógica de entrada/salida dentro del modelo

En el ejemplo original, la clase Perro (y la clase Animal) usaban Scanner y
System.out.println directamente dentro del modelo, mezclando la lógica de
negocio con la interfaz de usuario. Esto rompe el principio de responsabilidad
única (SRP).

Corrección:
- Se eliminaron Scanner y System.out del modelo.
- Toda la lectura de datos y mensajes al usuario se movió a la clase Main
  (paquete veterinaria.app).
- Las clases del modelo ahora solo reciben datos por constructor y exponen
  getters/setters y métodos de negocio.

b) Uso de null como estado de un enum

Originalmente se usaba null para indicar que un animal ya estaba sano, lo que
es un antipatrón porque obliga a hacer comparaciones con null y puede producir
NullPointerException.

Corrección:
- Se definió un valor explícito en el enum: SANO.
- Cuando se termina de tratar a un animal, se asigna el estado SANO en lugar
  de usar null.

c) Uso de arreglos de tamaño fijo en Veterinaria

La clase Veterinaria manejaba un arreglo de Animal de tamaño fijo, lo que hacía
difícil agregar o eliminar animales dinámicamente.

Corrección:
- Se reemplazó el arreglo por una lista (List<Animal>).
- Se agregó el método agregarAnimal(Animal) para encapsular la forma en que la
  veterinaria administra sus animales.
- Se expone una lista inmodificable con getAnimales() para evitar modificaciones
  externas accidentales.

d) Manejo de recursos (Scanner, Random) en las entidades

Las entidades no deberían crear ni cerrar recursos de entrada/salida: esto
pertenece a la capa de aplicación.

Corrección:
- El Scanner se maneja exclusivamente en Main.
- Cualquier comportamiento aleatorio se puede manejar desde la capa de servicio
  o aplicación, evitando que el modelo tenga dependencias innecesarias.

3. Beneficios de los cambios

- Código más limpio y modular.
- Facilidad para cambiar la interfaz de usuario sin tocar la lógica de negocio.
- Menos riesgo de errores por null y mejor uso del enum.
- Mejor escalabilidad, al permitir agregar más tipos de animales o más lógica
  de negocio sin romper la estructura actual.
