import java.io.*;
import java.util.*;

public class QuickSortFile {

    // Método QuickSort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Método partition
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Cambiar pivot a su posición final
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) throws Exception {

        // Leer archivo entrada.txt
        BufferedReader br = new BufferedReader(new FileReader("entrada.txt"));
        List<Integer> lista = new ArrayList<>();

        String linea;
        while ((linea = br.readLine()) != null) {
            lista.add(Integer.parseInt(linea.trim()));
        }
        br.close();

        // Convertir lista a arreglo
        int[] arr = lista.stream().mapToInt(i -> i).toArray();

        // Ordenar con QuickSort
        quickSort(arr, 0, arr.length - 1);

        // Guardar salida
        PrintWriter pw = new PrintWriter("salida_quicksort.txt");
        for (int n : arr) pw.println(n);
        pw.close();

        System.out.println("QuickSort completado. Revisa salida_quicksort.txt");
    }
}
