public class numberr{
    public  static void main(String[] args){
       int b= 5;

        for (int i = 1; i <= b; i++) {
            // Print spaces
            for (int j = b - i; j > 0; j--) {
                System.out.print(" ");
            }
            // Print numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println(); // Move to next row
        }
}
}