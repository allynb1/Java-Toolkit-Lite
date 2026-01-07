import java.util.Scanner;

public class ArrayToolkit {

    private static final int MAX_SIZE = 10;
    private static int[] array = new int[MAX_SIZE];
    private static int size = 0;

    public static void run(Scanner sc) {
        while (true) {
            System.out.println("\n--- Array Operations Toolkit ---");
            System.out.println("[1] Initialize / Input Array");
            System.out.println("[2] Traverse (Display)");
            System.out.println("[3] Insert (by index)");
            System.out.println("[4] Delete (by index or value)");
            System.out.println("[5] Search (by index or value)");
            System.out.println("[6] Update (by index)");
            System.out.println("[7] Check Empty");
            System.out.println("[8] Check Full");
            System.out.println("[9] Find Max");
            System.out.println("[10] Find Elements Greater Than");
            System.out.println("[11] Compare Adjacent Elements");
            System.out.println("[0] Back");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": initializeArray(sc); break;
                case "2": traverse(); break;
                case "3": insert(sc); break;
                case "4": delete(sc); break;
                case "5": search(sc); break;
                case "6": update(sc); break;
                case "7":
                    System.out.println("Is Empty: " + isEmpty());
                    traverse();
                    break;
                case "8":
                    System.out.println("Is Full: " + isFull());
                    traverse();
                    break;
                case "9": findMax(); break;
                case "10": findGreaterThan(sc); break;
                case "11": compareAdjacent(sc); break;
                case "0": return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ===== Initialize / Input =====

    private static void initializeArray(Scanner sc) {
        int n = readInt(sc, "How many elements do you want to input? (1-" + MAX_SIZE + "): ");
        if (n < 1 || n > MAX_SIZE) {
            System.out.println("Invalid size. Must be between 1 and " + MAX_SIZE + ".");
            return;
        }

        size = n;
        for (int i = 0; i < size; i++) {
            array[i] = readInt(sc, "Enter value [" + i + "]: ");
        }

        System.out.println("Array initialized.");
        traverse();
    }

    // ===== Core Operations =====

    private static boolean isEmpty() {
        return size == 0;
    }

    private static boolean isFull() {
        return size == MAX_SIZE;
    }

    private static void traverse() {
        System.out.print("Array: [ ");
        for (int i = 0; i < size; i++) {
            System.out.print("(" + array[i] + ") ");
        }
        System.out.println("]");
    }

    private static void insert(Scanner sc) {
        if (isFull()) {
            System.out.println("Array is full. Cannot insert.");
            return;
        }

        if (isEmpty()) {
            System.out.println("Array is empty. Tip: Use [1] Initialize first, OR insert at index 0.");
        }

        int index = readInt(sc, "Enter index to insert (0 to " + size + "): ");
        if (index < 0 || index > size) {
            System.out.println("Invalid index. Valid range: 0 to " + size);
            return;
        }

        int value = readInt(sc, "Enter value: ");

        for (int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }
        array[index] = value;
        size++;

        System.out.println("Inserted successfully.");
        traverse();
    }

    private static void delete(Scanner sc) {
        if (isEmpty()) {
            System.out.println("Array is empty.");
            return;
        }

        System.out.println("Delete by:");
        System.out.println("[1] Index");
        System.out.println("[2] Value");
        System.out.print("Choose: ");

        String choice = sc.nextLine().trim();

        if (choice.equals("1")) {
            int index = readInt(sc, "Enter index (0 to " + (size - 1) + "): ");
            if (index < 0 || index >= size) {
                System.out.println("Invalid index.");
                return;
            }

            for (int i = index; i < size - 1; i++) {
                array[i] = array[i + 1];
            }
            size--;

            System.out.println("Deleted successfully.");
            traverse();

        } else if (choice.equals("2")) {
            int value = readInt(sc, "Enter value to delete: ");

            int index = -1;
            for (int i = 0; i < size; i++) {
                if (array[i] == value) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("Value not found.");
                return;
            }

            for (int i = index; i < size - 1; i++) {
                array[i] = array[i + 1];
            }
            size--;

            System.out.println("Deleted successfully.");
            traverse();
        }
    }

    private static void search(Scanner sc) {
        if (isEmpty()) {
            System.out.println("Array is empty.");
            return;
        }

        System.out.println("Search by:");
        System.out.println("[1] Index");
        System.out.println("[2] Value");
        System.out.print("Choose: ");

        String choice = sc.nextLine().trim();

        if (choice.equals("1")) {
            int index = readInt(sc, "Enter index (0 to " + (size - 1) + "): ");
            if (index >= 0 && index < size) {
                System.out.println("Value at index " + index + ": " + array[index]);
            } else {
                System.out.println("Invalid index.");
            }
        } else if (choice.equals("2")) {
            int value = readInt(sc, "Enter value: ");
            for (int i = 0; i < size; i++) {
                if (array[i] == value) {
                    System.out.println("Found " + value + " at index " + i);
                    return;
                }
            }
            System.out.println("Value not found.");
        }

        traverse();
    }

    private static void update(Scanner sc) {
        if (isEmpty()) {
            System.out.println("Array is empty.");
            return;
        }

        int index = readInt(sc, "Enter index to update (0 to " + (size - 1) + "): ");
        if (index < 0 || index >= size) {
            System.out.println("Invalid index.");
            return;
        }

        int value = readInt(sc, "Enter new value: ");
        array[index] = value;

        System.out.println("Updated successfully.");
        traverse();
    }

    private static void findMax() {
        if (isEmpty()) {
            System.out.println("Array is empty.");
            return;
        }

        int max = array[0];
        for (int i = 1; i < size; i++) {
            if (array[i] > max) max = array[i];
        }
        System.out.println("Maximum value: " + max);
        traverse();
    }

    private static void findGreaterThan(Scanner sc) {
        if (isEmpty()) {
            System.out.println("Array is empty.");
            return;
        }

        int value = readInt(sc, "Enter a value: ");
        System.out.print("Elements greater than " + value + ": ");

        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (array[i] > value) {
                System.out.print("(" + array[i] + ") ");
                found = true;
            }
        }

        if (!found) System.out.print("None");
        System.out.println();
        traverse();
    }

    private static void compareAdjacent(Scanner sc) {
        if (size < 2) {
            System.out.println("Not enough elements to compare. Initialize at least 2 values.");
            return;
        }

        int index = readInt(sc, "Enter index (1 to " + (size - 1) + "): ");
        if (index < 1 || index >= size) {
            System.out.println("Invalid index.");
            return;
        }

        System.out.println(array[index] + " > " + array[index - 1] + " ? " + (array[index] > array[index - 1]));
        traverse();
    }

    // ===== Input Helper =====

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Try again.");
            }
        }
    }
}