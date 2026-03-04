
//change1
public class BankingCustomer {
    String Name;
    String Phone;
    int balance;

    public String getName() {
        return Name;
    }
    public void setName(String name) {
        Name = name;
    }

    public String getPhone() {
        return Phone;
    }
    public void setPhone(String phone) {
        Phone = phone;
    }

    public int getBalance() {
        return balance;
    }
    public void setBalance(int balance) {
        this.balance = balance;
    }

    
    public BankingCustomer(String name, String phone, int balance) {
        Name = name;
        Phone = phone;
        this.balance = balance;
    }

    

    public int balance() {
        return balance;
    }

    public void deposit(int amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    public void withdraw(int amount) {
        if (amount > balance) {
            System.out.println("Withdrawal failed! Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | New Balance: " + balance);
        }
    }
}