public class InvertedTriangle {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = rows; i >= 1; i--) {       // Outer loop for each row
            for (int j = 1; j <= i; j++) {      // Inner loop to print numbers
                System.out.print(j);
            }
            System.out.println();                // Move to next row
        }
    }
}
