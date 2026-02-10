public class BankAccount {
    int accountNumber;
    String name;
    float balance;

    BankAccount(int number, String holderName, float accountBalance){
        accountNumber = number;
        name = holderName;
        balance = accountBalance;
    }

    void display(){
        System.out.println("Account Number: " + accountNumber + "\nAccount Holder Name: " + name + "\nAccount Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount Account1 = new BankAccount(3015, "Sohail Ahmed", 500000);
        BankAccount Account2 = new BankAccount(3105, "Nikhil Kumar", 0);
        Account1.display();
        Account2.display();
    }
}
