package banksystemsample;

public class BankService {
    /**
     * 계좌 간 이체
     * @param accountFrom 출금계좌
     * @param AccountTo 입금계좌
     * @param amount 금액
     */
    public void transfer(Account accountFrom, Account AccountTo, int amount) {
        if (accountFrom == null || AccountTo == null) {
            throw new IllegalArgumentException("대상 계좌가 없습니다.");
        }

        /*
          하나라도 실패하면 변경되면 안됨
         */
        accountFrom.withdraw(amount);
        AccountTo.deposit(amount);
    }
}
