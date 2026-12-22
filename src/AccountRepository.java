import java.util.List;

public interface AccountRepository {

    Account accountMax();

    List<Account> lastLetter();

    List<Account> balanceRange(int from , int to);
}
