package week09;

public class Test6 {
    public static void main(String[] args) {

        Account6 a1 = new Account6(100);
        Account6 a2 = new Account6();

        a1.display();
        a2.display();

        a2.setBalance(2000);

        a1.display();
        a2.display();

        a1.deposit(500);

        a1.display();
        a2.display();

        a2.withdraw(200);

        a1.display();
        a2.display();

        Account6.setCount(20);

        Account6 a3 = new Account6();
        Account6 a4 = new Account6(700);

        a1.display();
        a2.display();
        a3.display();
        a4.display();
    }
}
