// Name: Twum Caleb Samuel
// Student ID: 22464700
// Question: Q1-Encapsulation

public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet Esther= new MoMoWallet("Esther Mensah", "0241234567", "1234");
        MoMoWallet Caleb = new MoMoWallet("Caleb Boateng", "0209876543", "4321");

        System.out.println("Valid deposit: " + Esther.deposit(8000));
        System.out.println("Deposit of 0: " + Esther.deposit(0));

        System.out.println("Wrong PIN: " + Esther.withdraw(100, "0000"));
        System.out.println("Good withdrawal: " + Esther.withdraw(500, "1234"));

        System.out.println("Transfer to Caleb: " + Esther.transfer(Caleb, 300, "1234"));
        System.out.println("Transfer to self: " + Esther.transfer(Esther, 50, "1234"));
        System.out.println("Transfer to null: " + Esther.transfer(null, 50, "1234"));

        System.out.println("More than balance: " + Esther.withdraw(10000, "1234"));
        System.out.println("Over daily limit: " + Esther.withdraw(4500, "1234"));

        System.out.println("Change PIN, wrong old PIN: " + Esther.changePin("0000", "5678"));
        System.out.println("Change PIN, bad new PIN: " + Caleb.changePin("4321", "12"));
        System.out.println("Change PIN, valid: " + Caleb.changePin("4321", "5678"));

        try {
            new MoMoWallet("Test User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(Esther);
        System.out.println(Caleb);
    }
} 
