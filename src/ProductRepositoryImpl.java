import java.util.ArrayList;
import java.util.List;

public class ProductRepositoryImpl implements ProductRepository {
    List<Product> products;

    ProductRepositoryImpl(List<Product> products) {
        this.products = products;
    }
    @Override
    public Product reversePriceDeleteZero(int id) {
        Product product1 = null;
        for (Product product : products) {
            if (product.getId() == id) {
                product1 = product;
                break;
            }
        }
        String price = product1.getPrice() + "";
        String box = "";
        String box1 = "";
        for (int i = 0; i < price.length(); i++) {
            if (price.charAt(i) == '0') {
                box = box + "";
            } else {
                box = box + price.charAt(i);
            }
        }
        for (int i = box.length()-1; i >=0 ; i--) {
            box1 = box1 + box.charAt(i);
        }
        product1.setPrice(Integer.parseInt(box1));
        return product1;
    }

    @Override
    public List<Product> rangePrice(int from, int to , int number) {
        List<Product> products1 = new ArrayList<>();
        for (Product product : products) {
            if (product.getPrice() > from && product.getPrice() < to) {
                int box = product.getPrice() * number;
                product.setPrice(box);
                products1.add(product);
            }
        }
        if (products1.isEmpty()) {
            throw new ProductNotFound("Product not found in range");
        }
        return products1;
    }

    @Override
    public Product startsWith(String word) {
        Product product = null;
        for (Product product1 : products) {
            if (product1.getName().startsWith(word) || product1.getName().endsWith(word)) {
                product = product1;
            }
        }
        return product;
    }

    @Override
    public int total() {
        int total1 = 0;
        for (Product product : products) {
            int amount = 0;
            int amountNumber = 0;
            String price = product.getPrice() + "";
            for (int i = 0; i <price.length(); i++) {
                if (price.charAt(i) == '0') {
                    amount++;
                }
            }
            for (int i = 0; i < product.getName().length(); i++) {
                if (Character.isDigit(product.getName().charAt(i))) {
                    amountNumber++;
                }
            }
            if (amount == 3 && amountNumber > 3) {
                total1 = total1 + product.getPrice();
            }
        }
        return total1;
    }

    @Override
    public int amount() {
        int amountProduct = 0;
        for (Product product : products) {
            int total = 0;
            String fp = product.getName().substring(0, product.getName().length() / 2);
            for (int i = 0; i < fp.length(); i++) {
                if (Character.isDigit(fp.charAt(i))) {
                    total++;
                }
            }
            if (total % 2 == 0) {
                amountProduct++;
            }
        }
        return amountProduct;
    }

    @Override
    public List<Product> doubleAAndB() {
        List<Product> products1 = new ArrayList<>();
        for (Product product : products) {
            String box= "";
            for (int i = 0; i < product.getName().length(); i++) {
                if (product.getName().charAt(i) == 'a') {
                    for (int j = 0; j < product.getName().length(); j++) {
                        box = box + product.getName().charAt(i);
                    }
                } else if (product.getName().charAt(i) == 'b') {
                    for (int j = 0; j < product.getName().length(); j++) {
                        box = box + product.getName().charAt(i);
                    }
                } else {
                    box = box + product.getName().charAt(i);
                }
            }
            product.setName(box);
            products1.add(product);
        }
        return products1;
    }

}
