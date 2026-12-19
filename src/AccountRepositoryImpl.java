import java.util.List;

public class AccountRepositoryImpl implements AccountRepository {
    List<Account> accounts;

    AccountRepositoryImpl(List<Account> accounts) {
        this.accounts = accounts;
    }


    @Override
    public Account accountMax() {
        Account accountMax = null;
        int max = 0;
        for (Account account : accounts) {
            if (account.getBalance() > max) {
                max = account.getBalance();
                accountMax = account;
            }
        }
        String balance = accountMax.getBalance() + "";
        String box = "";
        for (int i = 0; i < balance.length(); i++) {
            if (balance.charAt(i) == '1') {
                for (int j = 0; j < balance.length(); j++) {
                    box = box + balance.charAt(i);
                }
            } else if (balance.charAt(i) == '2') {
                for (int j = 0; j < balance.length(); j++) {
                    box = box + balance.charAt(i);
                }
            } else {
                box = box + balance.charAt(i);
            }
        }
        accountMax.setBalance(Integer.parseInt(box));
        return accountMax;
    }
}

