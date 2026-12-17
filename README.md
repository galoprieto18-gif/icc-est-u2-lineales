# Estructuras de datos lineales: Pilas

**Nombre:** Galo Prieto  

---

## Descripción
 
Proyecto en Java con ejemplos, demostraciones guiadas (Stack 2) y ejercicios prácticos (Stack 3) de pilas.
 
Una pila funciona como una fila de platos: el último que se pone es el primero que se saca. Se maneja con `push` (poner), `pop` (sacar), `peek` (ver el de arriba sin sacarlo) e `isEmpty` (ver si está vacía).

## Organización del proyecto
 
```text
src/
├── App.java
├── models/
│   └── Persona.java
└── stacks/
    ├── StacksEjemplos.java
    ├── demos/
    │   ├── StacksDemos.java
    │   ├── StackDemo1.java
    │   ├── StackDemo2.java
    │   └── StackDemo3.java
    └── exercises/
        ├── StacksExercises.java
        ├── StackEjercicio301.java
        ├── StackEjercicio302.java
        ├── StackEjercicio303.java
        ├── StackEjercicio305.java
        ├── StackEjercicio306.java
        ├── StackEjercicio307.java
        └── StackEjercicio308.java
```

## 2. Descripción de los Cambios y Módulos

### 2.1. Refactorización y organización (`src/`)

- **`src/stacks/StacksEjemplos.java`:** Se reubicó y cambió el nombre la clase de ejemplos base dentro del paquete `stacks`, conservando los métodos trabajados en clase (`runEjemplo1()`, `runEjemplo2()`, etc.).

- **`src/models/Persona.java`:** Se mantuvo la clase modelo al mismo nivel que `stacks` para compartirla entre los distintos paquetes del proyecto.

- **`src/stacks/demos/` y `src/stacks/exercises/`:** Se crearon los subpaquetes correspondientes para separar las demostraciones guiadas de los ejercicios prácticos.

### 2.2. Configuración de Git (`.gitignore`)

- Se configuró el archivo `.gitignore` en la raíz del proyecto para excluir archivos y carpetas generados al compilar y ejecutar, como `bin/`, `*.class` y archivos temporales o de entorno innecesarios.

- Se retiraron del seguimiento de Git los archivos compilados previamente versionados mediante el comando:

```bash
git rm -r --cached bin/
```
## Componentes
 
| Componente | Responsabilidad |
|---|---|
| `App.java` | Punto de entrada del proyecto. |
| `models/` | Modelos de datos compartidos. |
| `stacks/` | Ejemplos, demostraciones y ejercicios de pilas. |
| `demos/` | Demostraciones guiadas del material teórico (Stack 2). |
| `exercises/` | Soluciones de ejercicios prácticos (Stack 3). |
| `StacksEjemplos.java` | Ejemplos desarrollados en clase. |
| `StacksDemos.java` | Coordina las demostraciones. |
| `StacksExercises.java` | Coordina los ejercicios. |
 
## Ejecución
 
`App.java` es el único punto de entrada del proyecto.
 
Las clases coordinadoras ejecutan los ejemplos, las demostraciones y los ejercicios, y cada uno muestra sus resultados en la consola.
 
Se realizó un archivo de `StacksDemos.java` para controlar todos los `run()` de cada método y también un archivo de `StackExercises` para llamar a los `run()` de cada método de los ejercicios. 

Cada demostración y ejercicio está en un archivo independiente y se ejecuta con su método `run()`.

## Modelos compartidos
 
El paquete `models` contiene la clase que se usa en el ejemplo 3.
 
```java
public record Persona(int id, String name, int age) {
}
```
 
## Stack 2: Demostraciones guiadas
 
| Demostración | Cómo funciona |
|---|---|
| Demo 1: validación de delimitadores (`StackDemo1.java`) | El método `balanced` recorre el texto y guarda las aperturas en la pila. Cada cierre debe coincidir con la última apertura; si no coincide o sobran aperturas, el texto es inválido. |
| Demo 2: inversión de palabras (`StackDemo2.java`) | El método `reverse` pone cada palabra en la pila y al sacarlas salen al revés. `Java usa pilas` pasa a `pilas usa Java`. |
| Demo 3: evaluación posfija (`StackDemo3.java`) | El método `evaluate` guarda los números en la pila. Con cada operador saca los dos últimos, calcula y vuelve a guardar el resultado. Si la expresión está mal, lanza un error que `run()` captura con `try-catch`. |
 
## Stack 3: Ejercicios prácticos
 
| Ejercicio | Cómo funciona |
|---|---|
| 3.01 Registro de números (`StackEjercicio301.java`) | Antes de usar `peek` o `pop` revisa con `isEmpty()`. Si está vacía, escribe `Pila vacía`. |
| 3.02 Inversión de caracteres (`StackEjercicio302.java`) | El método `reverse` pone cada letra en la pila y al sacarlas forma la palabra al revés: `Java` pasa a `avaJ`. |
| 3.03 Últimos k elementos (`StackEjercicio303.java`) | El método `extraerFinales` saca hasta `k` elementos, o los que haya si son menos, y los devuelve en otra pila. Con `k` igual a 0 no toca nada. |
| 3.05 Decimal a binario (`StackEjercicio305.java`) | El método `convertirABinario` divide entre 2 y guarda cada residuo en la pila. Al sacarlos salen en el orden correcto: `13` pasa a `1101`. |
| 3.06 Copia de una pila (`StackEjercicio306.java`) | El método `copiarPila` pasa todo a una pila auxiliar, que queda al revés, y luego devuelve cada valor a la original y a la copia. Así las dos quedan en su orden. |
| 3.07 Eliminar un valor (`StackEjercicio307.java`) | El método `eliminarApariciones` saca todo de la pila: cuenta los valores buscados y guarda el resto en una auxiliar. Después devuelve lo guardado a la original. |
| 3.08 Diagnóstico de delimitadores (`StackEjercicio308.java`) | Es el validador del ejemplo 4, pero devuelve la posición del primer error. Si solo sobran aperturas devuelve el largo del texto, y si todo está bien devuelve `-1`. |
 
## 5. Tecnologías y herramientas utilizadas

- **Lenguaje:** Java version 25.
- **Entorno de desarrollo:** Visual Studio Code.
- **Control de versiones:** Git.
- **Repositorio remoto:** GitHub.
- **Estructura de datos:** Pilas (*Stack*).
