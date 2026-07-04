import java.util.*;

class Multidarray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows:");
        int row = sc.nextInt();

        System.out.println("Enter columns:");
        int column = sc.nextInt();

        int[][] arr1 = new int[row][column];
        int[][] arr2 = new int[row][column];

        // First array input
        System.out.println("Enter first array elements:");
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {
                arr1[i][j] = sc.nextInt();
            }
        }

        // Second array input
        System.out.println("Enter second array elements:");
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {
                arr2[i][j] = sc.nextInt();
            }
        }

        // Result arrays
        int[][] add = new int[row][column];
        int[][] sub = new int[row][column];
        int[][] mul = new int[row][column];

        // Arithmetic operations
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {

                add[i][j] = arr1[i][j] + arr2[i][j];

                sub[i][j] = arr1[i][j] - arr2[i][j];

                mul[i][j] = arr1[i][j] * arr2[i][j];
            }
        }

        // Addition
        System.out.println("\nAddition:");
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {
                System.out.print(add[i][j] + " ");
            }
            System.out.println();
        }

        // Subtraction
        System.out.println("\nSubtraction:");
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {
                System.out.print(sub[i][j] + " ");
            }
            System.out.println();
        }

        // Multiplication
        System.out.println("\nMultiplication:");
        for(int i = 0; i < row; i++) {
            for(int j = 0; j < column; j++) {
                System.out.print(mul[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}