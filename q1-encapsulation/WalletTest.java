
/*
 * Name: Ofei Alexander KWasi
 * Student ID: 22483354
 * Question 1: Encapsulation
 */

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Kwame Asante", "0559876543", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        // Test 1: Valid deposit
        System.out.println("\n1. Valid deposit:");
        System.out.println(wallet1.deposit(8000));
        
        // Test 2: Invalid deposit
        System.out.println("\n2. Invalid deposit:");
        System.out.println(wallet1.deposit(0));

        // Test 3: Withdrawal with wrong PIN
        System.out.println("\n3. Withdrawal with wrong PIN:");
        System.out.println(wallet1.withdraw(500, "9999"));

        // Test 4: Successful withdrawal
        System.out.println("\n4. Successful withdrawal:");
        System.out.println(wallet1.withdraw(1000, "1234"));

        // Test 5: Successful transfer
        System.out.println("\n5. Transfer to another wallet:");
        System.out.println(wallet1.transfer(wallet2, 2000, "1234"));

        // Test 6: Withdrawal larger than balance
        System.out.println("\n6. Withdrawal larger than balance:");
        System.out.println(wallet1.withdraw(6000, "1234"));

        // Test 7: Withdrawal exceeding daily limit
        System.out.println("\n7. Withdrawal exceeding daily limit:");
        System.out.println(wallet1.withdraw(2500, "1234"));

        // Test 8: Change PIN
        System.out.println("\n8. Change PIN:");
        System.out.println(wallet1.changePin("1234", "4321"));

        // Test 9: Invalid phone number
        System.out.println("\n9. Invalid phone number:");

        try {
            MoMoWallet wallet3 = new MoMoWallet(
                    "John Mensah", "1234567890", "1111");

        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        // Display both wallets
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nTransactions in wallet 1: "
                + wallet1.getTransactionCount());

        System.out.println("Transactions in wallet 2: "
                + wallet2.getTransactionCount());
    }
}
