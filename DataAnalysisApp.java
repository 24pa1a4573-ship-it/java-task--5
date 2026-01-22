import java.util.Scanner;

public class DataAnalysisApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ---------------- SINGLE DIMENSIONAL ARRAY ----------------
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        // Input elements
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        // Perform calculations
        int sum = calculateSum(numbers);
        double average = (double) sum / n;
        int max = findMax(numbers);
        int min = findMin(numbers);

        // Sort array manually
        bubbleSort(numbers);

        // Display results
        System.out.println("\n--- Array Analysis Results ---");
        System.out.printf("Sum: %d%n", sum);
        System.out.printf("Average: %.2f%n", average);
        System.out.printf("Maximum: %d%n", max);
        System.out.printf("Minimum: %d%n", min);

        System.out.print("Sorted Array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        // ---------------- MULTI DIMENSIONAL ARRAY ----------------
        System.out.println("\n\n--- 2D Array Demonstration ---");

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        // Traversing 2D array using nested loops
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // ---------------- EXCEPTION HANDLING ----------------
        try {
            // Intentionally accessing invalid index
            System.out.println("\nAccessing invalid index: " + numbers[n]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("\n⚠ Exception Caught: Array index out of bounds!");
        }

        sc.close();
    }

    // Method to calculate sum
    static int calculateSum(int[] arr) {
        int total = 0;
        for (int value : arr) {
            total += value;
        }
        return total;
    }

    // Method to find maximum value
    static int findMax(int[] arr) {
        int max = arr[0];
        for (int value : arr) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    // Method to find minimum value
    static int findMin(int[] arr) {
        int min = arr[0];
        for (int value : arr) {
            if (value < min) {
                min = value;
            }
        }
        return min;
    }

    // Manual Bubble Sort implementation
    static void bubbleSort(int[] arr) {
        int temp;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}