import javax.xml.transform.stax.StAXResult;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        /*Product product = new Product(1, "22Cucumber", 100, 10 , true);
        Product product1 = new Product(2, "2222Tomato", 2000, 20 , false);
        Product product2 = new Product(3, "222Potato", 3000, 30, true);
        List<Product> products = new ArrayList<>();
        products.add(product);
        products.add(product1);
        products.add(product2);
        ProductRepositoryImpl productRepositoryImple = new ProductRepositoryImpl(products);*/
        /*Product product3 = productRepositoryImple.reversePriceDeleteZero(3);
        System.out.println(product3);*/

        /*List<Product> products1 = productRepositoryImple.rangePrice(100, 400, 2);
        System.out.println(products1);*/

        /*Product product3 = productRepositoryImple.startsWith("abc");
        System.out.println(product3);*/

       /* int total = productRepositoryImple.total();
        System.out.println(total);*/
        /*int amount = productRepositoryImple.amount();
        System.out.println(amount);*/

        /*List<Product> products1 = productRepositoryImple.doubleAAndB();
        System.out.println(products1);*/

        Account account = new Account(1, "Alex", "Hurtz", 100, "123Abc", "123");
        Account account1 = new Account(2, "Tom", "Jali", 200, "456def", "456");
        Account account2 = new Account(3, "Alina", "Kuzmina", 3100, "789jhi", "789");
        List<Account> accounts = new ArrayList<>();
        accounts.add(account);
        accounts.add(account1);
        accounts.add(account2);
        AccountRepositoryImpl accountRepository = new AccountRepositoryImpl(accounts);

        /*Account account3 = accountRepository.accountMax();
        System.out.println(account3);*/
        /*List<Account> accounts1 = accountRepository.lastLetter();
        System.out.println(accounts1);*/

        /*List<Account> accounts1 = accountRepository.balanceRange(50, 250);
        System.out.println(accounts1);*/

        Account account3 = accountRepository.accountBalance(1, 200);
        System.out.println(account3);
    }
}
