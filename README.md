Data-Structure-Class_Solutions

Implementación desde cero de estructuras de datos fundamentales y algoritmos clásicos en Java, sin dependencias de java.util.Collections. El repositorio reúne más de 25 soluciones enfocadas en el manejo explícito de memoria dinámica mediante referencias, gestión de arreglos estáticos, recursividad y análisis de complejidad.

Arquitectura y Contenido

Todos los módulos se alojan en Estructura de Datos, organizados por unidad temática y paradigma de almacenamiento:

1. Estructuras Lineales Dinámicas (Listas Enlazadas)

• Listas_Simples: Implementación base de nodos enlazados unidireccionales con operaciones fundamentales de inserción (\(O(1)\) al inicio, \(O(n)\) al final), eliminación, búsqueda y recorrido.
• Unidad1_listas_enlazadas: Implementaciones completas y aplicaciones prácticas de:
	• Lista simplemente enlazada
	• Lista doblemente enlazada (navegación bidireccional)
	• Lista circular simple y circular doble

2. Recursividad y Estructuras Lineales Restringidas

• Unidad_2_Recursividad: Resolución de problemas algorítmicos mediante descomposición recursiva y control de pila de llamadas.
• Unidad_3_pilas: Estructuras LIFO (Last-In, First-Out) sobre arreglos estáticos y nodos dinámicos (\(O(1)\) en push, pop y peek), aplicadas a problemas de evaluación sintáctica y control de flujo.
• Unidad_4_Colas: Estructuras FIFO (First-In, First-Out) en variantes lineal, circular (optimización de espacio en arreglos mediante aritmética modular) y bicola (Deque).

3. Estructuras Jerárquicas y Algoritmos de Búsqueda

• ArbolesBinarios: Árboles Binarios de Búsqueda (ABB) con operaciones de inserción, localización, eliminación por casos (hoja, un hijo, dos hijos) y recorridos en profundidad (preorden, inorden, postorden).
• Busquedas: Implementación y contraste de búsqueda secuencial (\(O(n)\)) y búsqueda binaria (\(O(\log n)\)).

Entorno y Ejecución

• Lenguaje: Java (JDK 17+)
• Compatibilidad: Proyectos independientes ejecutables desde NetBeans, IntelliJ IDEA, Eclipse o línea de comandos (javac / java).
bash
git clone https://github.com/Emiliano2007-rtx/Data-Structure-Class_Solutions.git
cd Data-Structure-Class_Solutions
Usa el código con precaución.
Cada carpeta dentro de Estructura de Datos/ contiene su propio punto de entrada (Main.java) para compilar y ejecutar cada solución de forma aislada.