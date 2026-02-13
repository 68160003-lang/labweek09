package week09;

public class Account6 {

    private int accNo;
    private double balance;
    private static int count = 123;   // เลขบัญชีเริ่มต้น

    // Constructor แบบไม่รับค่า
    public Account6() {
        count++;
        accNo = count;
        balance = 0;
    }

    // Constructor รับค่า balance เริ่มต้น
    public Account6(double b) {
        count++;
        accNo = count;
        balance = b;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Not enough money to withdraw!!");
        } else {
            balance -= amount;
        }
    }

    public void setBalance(double b) {
        balance = b;
    }

    public static void setCount(int c) {
        count = c;
    }

    public void display() {
        System.out.println("A/C no: " + accNo + " Balance = " + balance);
    }
}


	      