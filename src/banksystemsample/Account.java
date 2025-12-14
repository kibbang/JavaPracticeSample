package banksystemsample;

public class Account {
    private final String name;
    private int balance;

    public Account(String name, int balance) {
        if (balance <= 0) {
            throw new IllegalArgumentException("잘못된 금액입니다.");
        }

        this.name = name;
        this.balance = balance;
    }

    /**
     * 입금
     *
     * @param depositAmount 입금액
     */
    public void deposit(int depositAmount) {
        if (depositAmount <= 0) {
            throw new IllegalArgumentException("잘못된 금액입니다.");
        }

        this.balance += depositAmount;
    }

    /**
     * 출금
     *
     * @param withdrawalAmount 출금액
     */
    public void withdraw(int withdrawalAmount) {
        if (withdrawalAmount <= 0) {
            throw new IllegalArgumentException("잘못된 금액입니다.");
        }

        /*
          잔액 체크
         */
        if (withdrawalAmount > this.balance) {
            throw new IllegalArgumentException("출금액이 잔액보다 큽니다.");
        }

        this.balance -= withdrawalAmount;
    }

    @Override
    public String toString() {
        return "땡칠은행 계좌{" +
                "계주 = '" + name + '\'' +
                ", 계좌 잔액 = " + balance +
                '}';
    }
}
