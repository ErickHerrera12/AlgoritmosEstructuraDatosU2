# Sistema de Gestión de Tareas con Pilas y Colas

Este proyecto es una aplicación de consola desarrollada en Java que implementa un sistema para la gestión de tareas pendientes. El objetivo principal es aplicar los conceptos de Tipos de Datos Abstractos (TDA), utilizando una Pila (Stack) para manejar las tareas pendientes y una Cola (Queue) para las tareas completadas.

Este software fue desarrollado como parte de la evaluación de la Unidad 2 para la asignatura de Algoritmos y Estructura de Datos.

## Tabla de Contenidos
1. [Descripción del Proyecto](#descripción-del-proyecto)
2. [Funcionalidades](#funcionalidades)
3. [Tecnologías Utilizadas](#tecnologías-utilizadas)
4. [Estructura del Proyecto](#estructura-del-proyecto)
5. [Diseño y Estructuras de Datos](#diseño-y-estructuras-de-datos)
    - [Pila para Tareas Pendientes](#pila-para-tareas-pendientes)
    - [Cola para Tareas Completadas](#cola-para-tareas-completadas)
6. [Instalación y Ejecución](#instalación-y-ejecución)
    - [Prerrequisitos](#prerrequisitos)
    - [Pasos para la Ejecución](#pasos-para-la-ejecución)
7. [Modo de Uso](#modo-de-uso)
8. [Detalle de Clases](#detalle-de-clases)
9. [Autor](#autor)

## Descripción del Proyecto

El sistema permite a un usuario administrar una lista de tareas a través de una interfaz de consola interactiva. Las operaciones básicas incluyen agregar nuevas tareas, marcar la tarea más reciente como completada, eliminarla, y visualizar las tareas pendientes. La lógica se centra en el principio LIFO (Last-In, First-Out) para las tareas activas, lo que significa que la última tarea añadida es la primera en ser atendida.

## Funcionalidades

*   **Agregar Tarea**: Permite al usuario agregar una nueva tarea a la lista de pendientes.
*   **Marcar Tarea como Completada**: Mueve la tarea más reciente de la lista de pendientes a la lista de completadas.
*   **Eliminar Tarea**: Descarta la tarea más reciente de la lista de pendientes de forma permanente.
*   **Ver Tareas Pendientes**: Muestra todas las tareas que están actualmente en la pila de pendientes.
*   **Ver Próxima Tarea**: Muestra cuál es la siguiente tarea a realizar (la que está en la cima de la pila) sin eliminarla.
*   **Salir**: Termina la ejecución del programa.

## Tecnologías Utilizadas

*   **Lenguaje de Programación**: Java
*   **JDK**: Versión 8 o superior.
*   **Librerías Estándar de Java**:
    *   `java.util.Stack` para la gestión de tareas pendientes.
    *   `java.util.Queue` (implementada con `java.util.LinkedList`) para las tareas completadas.
    *   `java.util.Scanner` para la entrada de datos del usuario.

## Estructura del Proyecto

El código fuente está organizado en paquetes para mantener una estructura limpia y escalable, separando modelos, servicios y la clase principal.

```
GestionDeTareas/
|
|-- src/
|   |-- com/
|   |   |-- universidad/
|   |   |   |-- gestor/
|   |   |   |   |-- Main.java             // Punto de entrada y manejo del menú
|   |   |   |   |-- models/
|   |   |   |   |   |-- Tarea.java        // Define el objeto Tarea
|   |   |   |   |-- services/
|   |   |   |   |   |-- GestorTareas.java // Lógica principal y manejo de estructuras
|
|-- doc/
|   |-- informe.html                      // Documentación del proyecto
|
|-- README.md                             // Este archivo
```

## Diseño y Estructuras de Datos

La elección de las estructuras de datos es fundamental para el funcionamiento del sistema.

### Pila para Tareas Pendientes

Se utiliza una `Stack<Tarea>` para almacenar las tareas pendientes. Esta estructura sigue el principio **LIFO (Last-In, First-Out)**. Esta decisión de diseño simula un flujo de trabajo en el que la tarea más reciente es la que tiene mayor prioridad o es la primera en ser atendida.

-   **`push()`**: Se usa para agregar una nueva tarea.
-   **`pop()`**: Se usa para eliminar o marcar como completada la tarea más reciente.
-   **`peek()`**: Se usa para consultar la próxima tarea sin modificar la pila.

### Cola para Tareas Completadas

Se utiliza una `Queue<Tarea>` para almacenar las tareas que han sido marcadas como completadas. Esta estructura sigue el principio **FIFO (First-In, First-Out)**, lo que permite mantener un registro cronológico del orden en que las tareas fueron finalizadas.

-   **`add()`**: Se usa para encolar una tarea que se ha movido desde la pila de pendientes.

## Instalación y Ejecución

Para compilar y ejecutar el proyecto localmente, sigue estos pasos.

### Prerrequisitos

Asegúrate de tener instalado el Kit de Desarrollo de Java (JDK) en tu sistema. Puedes verificarlo con el siguiente comando en tu terminal:

```bash
java -version
```

### Pasos para la Ejecución

1.  **Clonar el repositorio:**
    ```bash
    git clone https://github.com/ErickHerrera12/AlgoritmosEstructuraDatosU2.git
    ```

2.  **Navegar al directorio del proyecto:**
    ```bash
    cd AlgoritmosEstructuraDatosU2
    ```

3.  **Compilar los archivos Java:**
    Desde el directorio raíz (`AlgoritmosEstructuraDatosU2`), ejecuta el siguiente comando. El flag `-d` indica dónde guardar los archivos `.class` compilados.

    ```bash
    javac -d . src/com/universidad/gestor/models/Tarea.java src/com/universidad/gestor/services/GestorTareas.java src/com/universidad/gestor/Main.java
    ```

4.  **Ejecutar la aplicación:**
    Una vez compilado, ejecuta la clase principal desde el directorio raíz.

    ```bash
    java com.universidad.gestor.Main
    ```

## Modo de Uso

Al ejecutar el programa, se mostrará un menú interactivo en la consola:

```
======================================
   Sistema de Gestion de Tareas
======================================
1. Agregar nueva tarea pendiente
2. Marcar proxima tarea como completada
3. Eliminar proxima tarea pendiente
4. Ver todas las tareas pendientes
5. Ver proxima tarea a realizar
6. Salir
Seleccione una opcion:
```

El usuario debe ingresar el número correspondiente a la opción deseada y presionar Enter. El programa guiará al usuario para cualquier entrada adicional requerida (como la descripción de una nueva tarea).

## Detalle de Clases

*   **`Tarea.java`**: Clase modelo que representa una tarea individual. Contiene atributos como `id` y `descripcion`.
*   **`GestorTareas.java`**: Clase de servicio que contiene toda la lógica de negocio. Administra la pila de tareas pendientes y la cola de tareas completadas, y define los métodos para cada una de las funcionalidades del sistema.
*   **`Main.java`**: Es la clase principal y el punto de entrada de la aplicación (`main` method). Se encarga de mostrar el menú al usuario, capturar su entrada y llamar a los métodos correspondientes de la clase `GestorTareas`.

## Autor

*   **Erick Herrera** - [ErickHerrera12](https://github.com/ErickHerrera12)