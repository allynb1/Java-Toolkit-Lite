import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==============================");
            System.out.println("Java Toolkit (Lite)");
            System.out.println("==============================");
            System.out.println("[1] Array Operations");
            System.out.println("[2] Sorting Tools");
            System.out.println("[3] Matrix Tools");
            System.out.println("[0] Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    ArrayToolkit.run(sc);
                    break;
                case "2":
                    SortingToolkit.run(sc);
                    break;
                case "3":
                    MatrixToolkit.run(sc);
                    break;
                case "0":
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
