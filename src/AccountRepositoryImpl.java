import java.util.ArrayList;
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

    @Override
    public List<Account> lastLetter() {
        List<Account> accounts1 = new ArrayList<>();
        for (Account account : accounts) {
            String balance = account.getBalance() + "";
            String box = "";
            if (balance.length() % 2 == 0) {
                for (int i = 0; i < account.getName().length(); i++) {
                    String other = account.getName().substring(0, account.getName().length() - 1);
                    String lastLetter = account.getName().substring(account.getName().length() - 1);
                    for (int j = 0; j < account.getName().length(); j++) {
                        box = box + lastLetter;
                    }
                    box = box + other + lastLetter;
                }
            }
            account.setName(box);
            accounts1.add(account);
            }
        return accounts1;
        }

    @Override
    public List<Account> balanceRange(int from, int to) {
        List<Account> accounts1 = new ArrayList<>();
        int total = 0;
        for (Account account : accounts) {
            String box = "";
            if (account.getBalance() > from && account.getBalance() < to) {
                total++;
                String first = account.getName().substring(0, 1);
                String last = account.getName().substring(account.getName().length() - 1);
                String name = account.getName().substring(1, account.getName().length() - 1);
                for (int i = 0; i < total; i++) {
                    box = box + first;
                }
                box = box + name;
                for (int i = 0; i < total; i++) {
                    box = box + last;
                }
                account.setName(box);
                accounts1.add(account);
            }
        }
        return accounts1;
    }

    @Override
    public Account accountBalance(int id , int number) {
        Account account1 = null;
        for (Account account : accounts) {
            if (account.getId() == id) {
                account.setBalance(number);
                account1 = account;
            }
        }
        return account1;
    }
}

