# PC: Stack 2 — Demostraciones y ejercicios (Pilas en Java)

**Nombre:** Galo Patricio Prieto Tapia  
**Carrera:** Ingeniería en Ciencias de la Computación  
**Universidad:** Universidad Politécnica Salesiana  

---

## 1. Estructura del Proyecto

Se reorganizó el código fuente separando los ejemplos vistos en clase, las demostraciones guiadas, el modelo compartido y la carpeta destinada a los ejercicios prácticos. También se actualizaron los paquetes, las importaciones y las referencias correspondientes.

```text
icc-est-u2-lineales/
├── .gitignore
├── README.md
├── .vscode/
│   └── settings.json
├── lib/
└── src/
    ├── App.java
    ├── Models/
    │   └── Persona.java
    └── stacks/
        ├── StacksEjemplos.java
        ├── demos/
        │   ├── StackDemo1.java
        │   ├── StackDemo2.java
        │   ├── StackDemo3.java
        │   └── StacksDemos.java
        └── execersis/
```

## 2. Descripción de los Cambios y Módulos

### 2.1. Refactorización y organización (`src/`)

- **`src/stacks/StacksEjemplos.java`:** Se reubicó y renombró la clase de ejemplos base dentro del paquete `stacks`, conservando los métodos trabajados en clase (`runEjemplo1()`, `runEjemplo2()`, etc.).
- **`src/Models/Persona.java`:** Se mantuvo la clase modelo al mismo nivel que `stacks` para compartirla entre los distintos paquetes del proyecto.
- **`src/stacks/demos/` y `src/stacks/execersis/`:** Se crearon los subpaquetes correspondientes para separar las demostraciones guiadas de los ejercicios prácticos.

### 2.2. Configuración de Git (`.gitignore`)

- Se configuró el archivo `.gitignore` en la raíz del proyecto para excluir archivos y carpetas generados al compilar y ejecutar, como `bin/`, `*.class` y archivos temporales o de entorno innecesarios.
- Se retiraron del seguimiento de Git los archivos compilados previamente versionados mediante el comando:

```bash
git rm -r --cached bin/
```

### 2.3. Demostraciones guiadas (`stacks.demos`)

Se adaptaron las tres demostraciones guiadas en clases independientes dentro de `src/stacks/demos/`. Se eliminaron sus métodos `main()`, encapsulando la ejecución y las pruebas en un método público `run()`. Se conservó la lógica y los métodos auxiliares, incorporando bloques `try-catch` para controlar las excepciones esperadas y evitar que un fallo en un caso de prueba interrumpa la ejecución del resto.

- **`StackDemo1.java` (2.1 — Validación de delimitadores):** Comprueba el balanceo correcto de paréntesis, corchetes y llaves utilizando una pila.
- **`StackDemo2.java` (2.2 — Inversión del orden de palabras):** Invierte el orden de las palabras de una frase aprovechando el comportamiento LIFO (*Last In, First Out*) de la pila.
- **`StackDemo3.java` (2.3 — Evaluación de expresiones posfijas):** Evalúa expresiones aritméticas en notación posfija mediante una pila, manejando excepciones ante expresiones mal formadas.
- **`StacksDemos.java`:** Clase coordinadora cuyo constructor invoca los métodos `run()` de `StackDemo1`, `StackDemo2` y `StackDemo3`, sin concentrar la lógica interna de cada demostración.
- **`App.java`:** Punto de entrada principal del proyecto, encargado únicamente de instanciar `StacksDemos` para ejecutar todas las demostraciones.

## 3. Resumen de Clases y Demostraciones

| Clase / Archivo | Paquete / Ubicación | Responsabilidad principal |
|---|---|---|
| `App.java` | `src/` | Punto de entrada que instancia `StacksDemos` para ejecutar las demostraciones. |
| `Persona.java` | `src/Models/` | Modelo de datos compartido dentro del proyecto. |
| `StacksEjemplos.java` | `src/stacks/` | Contiene los ejemplos de operaciones con pilas trabajados en clase. |
| `StackDemo1.java` | `src/stacks/demos/` | Validación de delimitadores mediante pilas. |
| `StackDemo2.java` | `src/stacks/demos/` | Inversión del orden de palabras utilizando pilas. |
| `StackDemo3.java` | `src/stacks/demos/` | Evaluación de expresiones posfijas mediante pilas. |
| `StacksDemos.java` | `src/stacks/demos/` | Coordina la ejecución secuencial de las tres demostraciones. |

## 4. Ejecución del Proyecto

Para ejecutar las demostraciones, se debe iniciar la clase principal `App.java`.

Esta clase instancia `StacksDemos`, que se encarga de ejecutar secuencialmente las tres demostraciones mediante sus respectivos métodos `run()`.

## 5. Tecnologías y herramientas utilizadas

- **Lenguaje:** Java.
- **Entorno de desarrollo:** Visual Studio Code.
- **Control de versiones:** Git.
- **Repositorio remoto:** GitHub.
- **Estructura de datos:** Pilas (*Stack*).
