package banksystemsample;

public class Main {
    public static void main(String[] args) {
        Account account1 = new Account("기빵이", 100);
        Account account2 = new Account("땡칠이", 10000);

        System.out.println(account1);
        System.out.println("==========");
        System.out.println(account2);
        System.out.println("==========");

        account1.deposit(50000);
        System.out.println(account1);
        System.out.println("==========");

        account2.deposit(50000);
        System.out.println(account2);
        System.out.println("==========");

        account1.withdraw(30000);
        System.out.println(account1);
        System.out.println("==========");

        account2.withdraw(20000);
        System.out.println(account2);
        System.out.println("==========");

        System.out.println("===========계좌 이체==============");
        BankService bankService = new BankService();
        bankService.transfer(account1, account2, 500);

        System.out.println(account1);
        System.out.println(account2);
    }
}
