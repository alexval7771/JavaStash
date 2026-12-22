import java.util.List;

public interface AccountRepository {

    Account accountMax();

    List<Account> lastLetter();

    List<Account> balanceRange(int from , int to);

    Account accountBalance(int id ,int number);

}
