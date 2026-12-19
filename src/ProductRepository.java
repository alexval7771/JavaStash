import java.util.List;

public interface ProductRepository {
    Product reversePriceDeleteZero(int id);

    List<Product> rangePrice(int from, int to , int number);

    Product startsWith(String word);

    int total();

    int amount();

    List<Product> doubleAAndB();


}
