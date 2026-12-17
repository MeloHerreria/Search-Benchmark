
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] unsortedArray = {
                45, 12, 78, 3, 56,
                89, 21, 10, 67, 34
        };

        LinearSearch linear = new LinearSearch();
        BinarySearch binary = new BinarySearch();

        System.out.println("--");
        System.out.println("     RETO DE BUSQUEDA");
        System.out.println("--");

        System.out.println("\nArreglo original:");
        System.out.println(Arrays.toString(unsortedArray));

        System.out.print("\nIngrese el numero que desea buscar: ");
        int target = scanner.nextInt();

        // Linear Search
        System.out.println("\n--- BUSQUEDA NO BINARIA ---");

        int linearResult = linear.search(unsortedArray, target);

        System.out.println("Algoritmo: Busqueda lineal");
        System.out.println("Precondicion: No necesita ordenamiento");
        System.out.println("Complejidad: O(n)");
        System.out.println("Costo de preparacion: Ninguno");

        if (linearResult != -1) {
            System.out.println("Resultado: Elemento encontrado");
            System.out.println("Posicion: " + linearResult);
        } else {
            System.out.println("Resultado: Elemento no encontrado");
        }

        // Binary Search
        int[] sortedArray = unsortedArray.clone();
        Arrays.sort(sortedArray);

        System.out.println("\n--- BUSQUEDA BINARIA ---");

        System.out.println("Arreglo ordenado:");
        System.out.println(Arrays.toString(sortedArray));

        int binaryResult = binary.search(sortedArray, target);

        System.out.println("Algoritmo: Busqueda binaria");
        System.out.println("Precondicion: Arreglo ordenado");
        System.out.println("Complejidad: O(log n)");
        System.out.println("Costo de preparacion: O(n log n)");

        if (binaryResult != -1) {
            System.out.println("Resultado: Elemento encontrado");
            System.out.println("Posicion: " + binaryResult);
        } else {
            System.out.println("Resultado: Elemento no encontrado");
        }

        scanner.close();
    }
}

