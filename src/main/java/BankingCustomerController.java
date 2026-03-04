


public class BankingCustomerController {

    public static void main(String[] args) {

        BankingCustomer bc = new BankingCustomer("Siva", "999999999", 5000);

        bc.setName("Ram");
        bc.setPhone("9999000000");
        bc.setBalance(10000);

        System.out.println(bc.getName() + " " + bc.getBalance() + " " + bc.getPhone());

        
        bc.deposit(2000);
        bc.withdraw(500);
        bc.withdraw(20000); // will fail due to insufficient balance

        System.out.println("Final Balance: " + bc.balance());
    }
}