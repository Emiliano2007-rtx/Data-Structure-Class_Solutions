# Data-Structure-Class_Solutions

**Implementación desde cero de estructuras de datos fundamentales y algoritmos clásicos en Java**, sin dependencias de `java.util.Collections`.

El repositorio reúne más de **25 soluciones** enfocadas en el manejo explícito de memoria dinámica mediante referencias, gestión de arreglos estáticos, recursividad y análisis de complejidad.

---

## Arquitectura y Contenido

Todos los módulos se alojan en `Estructura de Datos/`, organizados por unidad temática y paradigma de almacenamiento.

### 1. Estructuras Lineales Dinámicas (Listas Enlazadas)

- **`Listas_Simples`**

  Implementaciones de las principales variantes de listas enlazadas:

  - Lista simplemente enlazada.
  - Lista doblemente enlazada (navegación bidireccional).
  - Lista circular simple.
  - Lista circular doble.

  Incluye operaciones fundamentales de inserción, eliminación, búsqueda y recorrido de nodos.

- **`Unidad1_listas_enlazadas`**

  Implementación de una **agenda utilizando una lista enlazada**, aplicando los conceptos de almacenamiento dinámico y manipulación de nodos para gestionar registros.

### 2. Recursividad y Estructuras Lineales Restringidas

- **`Unidad_2_Recursividad`**

  Resolución de problemas algorítmicos mediante descomposición recursiva y control de pila de llamadas.

- **`Unidad_3_pilas`**

  Estructuras LIFO (*Last-In, First-Out*) sobre arreglos estáticos y nodos dinámicos.

  - Operaciones `push`, `pop` y `peek`.
  - Complejidad `O(1)` en operaciones fundamentales.
  - Aplicaciones en evaluación sintáctica y control de flujo.

- **`Unidad_4_Colas`**

  Estructuras FIFO (*First-In, First-Out*) en diferentes variantes:

  - Cola lineal.
  - Cola circular (optimización de espacio en arreglos mediante aritmética modular).
  - Bicola (*Deque*).

### 3. Estructuras Jerárquicas y Algoritmos de Búsqueda

- **`ArbolesBinarios`**

  Árboles Binarios de Búsqueda (ABB) con:

  - Operaciones de inserción y localización.
  - Eliminación por casos (hoja, un hijo, dos hijos).
  - Recorridos en profundidad:
    - Preorden.
    - Inorden.
    - Postorden.

- **`Busquedas`**

  Implementación y contraste de algoritmos de búsqueda:

  - Búsqueda secuencial: `O(n)`.
  - Búsqueda binaria: `O(log n)`.

---

## Entorno y Ejecución

| Característica | Especificación |
|:---|:---|
| **Lenguaje** | Java |
| **Versión** | JDK 17+ |
| **Compatibilidad** | NetBeans, IntelliJ IDEA, Eclipse |
| **Ejecución** | `javac` / `java` |

### Clonar repositorio

```bash
git clone https://github.com/Emiliano2007-rtx/Data-Structure-Class_Solutions.git

cd Data-Structure-Class_Solutions