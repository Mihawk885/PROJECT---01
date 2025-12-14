import java.util.Scanner;

public class FixedDepositNIB {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean run = true;

        while (run) {

            System.out.print("Enter deposit amount (min Rs. 1000): ");
            double principal = sc.nextDouble();

            if (principal < 1000) {
                System.out.println("❌ Error: Minimum deposit is Rs. 1000.\n");
                continue;
            }

            System.out.print("Enter duration in years (max 5): ");
            int years = sc.nextInt();

            if (years < 1 || years > 5) {
                System.out.println("❌ Error: Duration must be 1–5 years.\n");
                continue;
            }

            System.out.print("Enter interest rate (8–12%): ");
            double rate = sc.nextDouble();

            if (rate < 8 || rate > 12) {
                System.out.println("❌ Error: Interest rate must be between 8% and 12%.\n");
                continue;
            }

            // monthly compounding            
            double monthlyRate = rate / 100 / 12;
            double maturityAmount = principal * Math.pow(1 + monthlyRate, 12 * years);

            // processing fee = 0.5% of principal
            double processingFee = principal * 0.005;

            double finalAmount = maturityAmount - processingFee;

            System.out.println("\n--------- NIB FD SUMMARY ---------");
            System.out.println("Deposit Amount : Rs. " + principal);
            System.out.println("Years          : " + years);
            System.out.println("Interest Rate  : " + rate + "%");
            System.out.println("Processing Fee : Rs. " + processingFee);
            System.out.printf("Maturity Amount: Rs. %.2f\n", maturityAmount);
            System.out.printf("Amount After Fee: Rs. %.2f\n", finalAmount);
            System.out.println("----------------------------------\n");

            System.out.print("Do another calculation? (yes/no): ");
            String again = sc.next();

            if (!again.equalsIgnoreCase("yes")) {
                run = false;
            }
        }

        System.out.println("Thank you for using FixedDepositNIB!");
        sc.close();
    }
}
