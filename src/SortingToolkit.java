import java.util.Scanner;

public class SortingToolkit {

    public static void run(Scanner sc) {
        while (true) {
            System.out.println("\n--- Sorting Tools (Sort + Find Two Minimums) ---");

            int n = readN(sc);

            int[] sequence = new int[n];
            System.out.println();
            for (int i = 0; i < n; i++) {
                sequence[i] = readPositiveInt(sc, "Enter a positive integer (" + (n - i) + " remaining): ");
            }

            // Show original
            System.out.println("\nOriginal Sequence:");
            printArray(sequence);

            // Find two minimums (values + original indices)
            TwoMins mins = findTwoMinimums(sequence);

            // Sort ascending (selection sort, matches your original approach)
            selectionSort(sequence);

            // Output mins and positions
            System.out.println("\nMinimum number1: " + mins.min1 + "\nPosition: " + mins.index1);
            System.out.println("\nMinimum number2: " + mins.min2 + "\nPosition: " + mins.index2);

            // Show sorted
            System.out.println("\nSorted Sequence:");
            printArray(sequence);

            // Ask for another run or go back to Main menu
            if (!askAnotherRun(sc)) {
                return; // back to main toolkit menu
            }
        }
    }

    // ===== Core logic (from your old Sorting App) =====

    private static int readN(Scanner sc) {
        int n;
        while (true) {
            System.out.print("Enter the number of elements (>= 2): ");
            try {
                n = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                n = -1;
            }
            if (n < 2) {
                System.out.println("\nError: Please enter an integer that is greater or equal to 2.\n");
            } else {
                return n;
            }
        }
    }

    private static int readPositiveInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            int num;
            try {
                // allow only integer input
                num = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid positive integer.");
                continue;
            }

            if (num < 0) {
                System.out.println("Error: Please enter a positive integer.");
            } else {
                return num;
            }
        }
    }

    private static TwoMins findTwoMinimums(int[] a) {
        int min1 = a[0];
        int min2 = a[1];
        int index1 = 0;
        int index2 = 1;

        // Ensure min1 <= min2
        if (min1 > min2) {
            int temp = min1; min1 = min2; min2 = temp;
            temp = index1; index1 = index2; index2 = temp;
        }

        for (int i = 2; i < a.length; i++) {
            int current = a[i];
            if (current < min1) {
                min2 = min1;
                index2 = index1;
                min1 = current;
                index1 = i;
            } else if (current < min2) {
                min2 = current;
                index2 = i;
            }
        }

        return new TwoMins(min1, index1, min2, index2);
    }

    // Selection sort (same strategy as your old code)
    private static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = a[i];
            a[i] = a[minIndex];
            a[minIndex] = temp;
        }
    }

    private static boolean askAnotherRun(Scanner sc) {
        while (true) {
            System.out.print("\nDo you want to do another run? (yes/no): ");
            String answer = sc.nextLine().trim().toLowerCase();

            if (answer.equals("yes")) {
                System.out.println();
                return true;
            } else if (answer.equals("no")) {
                return false; // back to toolkit main menu
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
            }
        }
    }

    private static void printArray(int[] a) {
        for (int v : a) {
            System.out.print(v + " ");
        }
        System.out.println();
    }

    // Small helper record/class to return mins neatly
    private static class TwoMins {
        final int min1;
        final int index1;
        final int min2;
        final int index2;

        TwoMins(int min1, int index1, int min2, int index2) {
            this.min1 = min1;
            this.index1 = index1;
            this.min2 = min2;
            this.index2 = index2;
        }
    }
}
