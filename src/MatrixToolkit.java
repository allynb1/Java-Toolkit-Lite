import java.util.Scanner;

public class MatrixToolkit {

    private static final int MAX_DIM = 10;

    // Stored matrices (so user can input once, then operate many times)
    private static Matrix[] matrices = new Matrix[0];

    public static void run(Scanner sc) {
        while (true) {
            System.out.println("\n--- Matrix Toolkit ---");
            System.out.println("[1] Initialize / Input Matrices");
            System.out.println("[2] Display Matrices");
            System.out.println("[3] Add Two Matrices (A + B)");
            System.out.println("[4] Multiply Two Matrices (A x B)");
            System.out.println("[5] Multiply Matrix by Constant (k x A)");
            System.out.println("[6] Diagonalize a Matrix (set diagonal to value, others 0)");
            System.out.println("[0] Back");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    matrices = inputMatrices(sc);
                    break;
                case "2":
                    displayMatrices();
                    break;
                case "3":
                    addTwoMatrices(sc);
                    break;
                case "4":
                    multiplyTwoMatrices(sc);
                    break;
                case "5":
                    multiplyByConstant(sc);
                    break;
                case "6":
                    diagonalize(sc);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // =========================
    // INPUT / DISPLAY
    // =========================

    private static Matrix[] inputMatrices(Scanner sc) {
        int count = readIntRange(sc, "How many matrices do you want to input? (1-10): ", 1, 10);
        Matrix[] mats = new Matrix[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nMatrix " + (i + 1) + " input:");
            int rows = readIntRange(sc, "Enter rows (1-" + MAX_DIM + "): ", 1, MAX_DIM);
            int cols = readIntRange(sc, "Enter cols (1-" + MAX_DIM + "): ", 1, MAX_DIM);

            Matrix m = new Matrix(rows, cols);

            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    m.data[r][c] = readInt(sc, "Enter element [" + (r + 1) + "][" + (c + 1) + "]: ");
                }
            }

            mats[i] = m;
        }

        System.out.println("\nSaved " + mats.length + " matrix/matrices.");
        return mats;
    }

    private static void displayMatrices() {
        if (!requireMatricesAtLeast(1)) return;

        System.out.println("\n--- Saved Matrices ---");
        for (int i = 0; i < matrices.length; i++) {
            Matrix m = matrices[i];
            System.out.println("Matrix " + (i + 1) + " (" + m.rows + " x " + m.cols + "):");
            m.print();
            System.out.println("--------------------------------");
        }
    }

    // =========================
    // OPERATIONS
    // =========================

    private static void addTwoMatrices(Scanner sc) {
        if (!requireMatricesAtLeast(2)) return;

        int a = pickMatrixIndex(sc, "Choose Matrix A index (1-" + matrices.length + "): ");
        int b = pickMatrixIndex(sc, "Choose Matrix B index (1-" + matrices.length + "): ");

        Matrix A = matrices[a];
        Matrix B = matrices[b];

        if (A.rows != B.rows || A.cols != B.cols) {
            System.out.println("Cannot add: Matrices must have the same dimensions.");
            return;
        }

        Matrix C = Matrix.add(A, B);
        System.out.println("\nResult (A + B):");
        C.print();
    }

    private static void multiplyTwoMatrices(Scanner sc) {
        if (!requireMatricesAtLeast(2)) return;

        int a = pickMatrixIndex(sc, "Choose Matrix A index (1-" + matrices.length + "): ");
        int b = pickMatrixIndex(sc, "Choose Matrix B index (1-" + matrices.length + "): ");

        Matrix A = matrices[a];
        Matrix B = matrices[b];

        if (A.cols != B.rows) {
            System.out.println("Cannot multiply: cols(A) must equal rows(B).");
            System.out.println("A is " + A.rows + "x" + A.cols + " and B is " + B.rows + "x" + B.cols);
            return;
        }

        Matrix C = Matrix.multiply(A, B);
        System.out.println("\nResult (A x B):");
        C.print();
    }

    private static void multiplyByConstant(Scanner sc) {
        if (!requireMatricesAtLeast(1)) return;

        int idx = pickMatrixIndex(sc, "Choose matrix index (1-" + matrices.length + "): ");
        int k = readInt(sc, "Enter constant value k: ");

        Matrix result = Matrix.multiplyByConstant(matrices[idx], k);
        System.out.println("\nResult (k x Matrix), k = " + k + ":");
        result.print();
    }

    private static void diagonalize(Scanner sc) {
        if (!requireMatricesAtLeast(1)) return;

        int idx = pickMatrixIndex(sc, "Choose matrix index (1-" + matrices.length + "): ");
        Matrix m = matrices[idx];

        if (m.rows != m.cols) {
            System.out.println("Diagonalize requires a square matrix (rows == cols).");
            return;
        }

        int diagVal = readInt(sc, "Enter diagonal value: ");
        Matrix d = Matrix.diagonalize(m.rows, diagVal);

        System.out.println("\nDiagonalized Matrix:");
        d.print();
    }

    // =========================
    // HELPERS
    // =========================

    private static boolean requireMatricesAtLeast(int n) {
        if (matrices.length < n) {
            System.out.println("No matrices saved yet. Choose [1] Initialize / Input Matrices first.");
            return false;
        }
        return true;
    }

    // returns 0-based index
    private static int pickMatrixIndex(Scanner sc, String prompt) {
        while (true) {
            int val = readInt(sc, prompt);
            int idx = val - 1;
            if (idx >= 0 && idx < matrices.length) return idx;
            System.out.println("Invalid index. Choose between 1 and " + matrices.length + ".");
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static int readIntRange(Scanner sc, String prompt, int min, int max) {
        while (true) {
            int v = readInt(sc, prompt);
            if (v >= min && v <= max) return v;
            System.out.println("Please enter a value from " + min + " to " + max + ".");
        }
    }

    // =========================
    // MATRIX CLASS
    // =========================

    private static class Matrix {
        final int rows;
        final int cols;
        final int[][] data;

        Matrix(int rows, int cols) {
            this.rows = rows;
            this.cols = cols;
            this.data = new int[rows][cols];
        }

        void print() {
            for (int r = 0; r < rows; r++) {
                System.out.print("[ ");
                for (int c = 0; c < cols; c++) {
                    System.out.printf("%6d", data[r][c]);
                }
                System.out.println(" ]");
            }
        }

        static Matrix add(Matrix A, Matrix B) {
            Matrix C = new Matrix(A.rows, A.cols);
            for (int r = 0; r < A.rows; r++) {
                for (int c = 0; c < A.cols; c++) {
                    C.data[r][c] = A.data[r][c] + B.data[r][c];
                }
            }
            return C;
        }

        static Matrix multiply(Matrix A, Matrix B) {
            Matrix C = new Matrix(A.rows, B.cols);
            for (int i = 0; i < C.rows; i++) {
                for (int j = 0; j < C.cols; j++) {
                    int sum = 0;
                    for (int k = 0; k < A.cols; k++) {
                        sum += A.data[i][k] * B.data[k][j];
                    }
                    C.data[i][j] = sum;
                }
            }
            return C;
        }

        static Matrix multiplyByConstant(Matrix A, int k) {
            Matrix C = new Matrix(A.rows, A.cols);
            for (int r = 0; r < A.rows; r++) {
                for (int c = 0; c < A.cols; c++) {
                    C.data[r][c] = A.data[r][c] * k;
                }
            }
            return C;
        }

        // Diagonalization in your original style: diagonal = diagVal, off-diagonal = 0
        static Matrix diagonalize(int n, int diagVal) {
            Matrix D = new Matrix(n, n);
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    D.data[i][j] = (i == j) ? diagVal : 0;
                }
            }
            return D;
        }
    }
}
