# QuickSortFile.java

## Descripción

Este programa en Java implementa el algoritmo de **QuickSort** para ordenar números enteros leídos desde un archivo de texto (`entrada.txt`). El resultado ordenado se guarda en otro archivo (`salida_quicksort.txt`). La idea es demostrar el funcionamiento de QuickSort con archivos y manejo básico de entrada/salida y estructuras de datos en Java.

## Uso

1. **Preparar archivo de entrada:**  
   Crea un archivo llamado `entrada.txt` en el mismo directorio donde está este código.  
   Escribe los números a ordenar, uno por línea. Por ejemplo:
   ```
   12
   5
   8
   1
   16
   ```

2. **Ejecutar el programa:**  
   Compila y ejecuta el archivo:
   ```
   javac QuickSortFile.java
   java QuickSortFile
   ```

3. **Verificar Resultado:**  
   Se creará un archivo llamado `salida_quicksort.txt`, donde estarán los números ordenados de menor a mayor, uno por línea.

## Estructura del código

- **Método `quickSort`:**  
  Implementa el algoritmo recursivo de QuickSort sobre un arreglo de enteros.
- **Método `partition`:**  
  Realiza la división del arreglo con base en el pivote, parte esencial del algoritmo.
- **Lectura del archivo:**  
  Utiliza `BufferedReader` para leer todos los números desde `entrada.txt` y los almacena en una lista.
- **Conversión y ordenamiento:**  
  Convierte la lista a arreglo y lo ordena usando QuickSort.
- **Escritura del archivo:**  
  Utiliza `PrintWriter` para guardar el resultado ordenado en `salida_quicksort.txt`.

## Notas para el profesor

- El programa puede manejar cualquier cantidad de números (limitado por la memoria de la máquina).
- QuickSort es un algoritmo eficiente de ordenamiento, con complejidad promedio O(n log n).
- Se recomienda ejecutar en un entorno con Java instalado.  
- El código es comentado y puede adaptarse para otras formas de entrada/salida.

## Créditos

Autor: DraxTokilled  
Repositorio: [QuickShort](https://github.com/DraxTokilled/QuickShort)
