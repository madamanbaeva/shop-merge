import java.util.*;

public class CartService {
    List<String> items = new ArrayList<>();

    // add
    void addItem(String item) { items.add(item); }

    // ----- total -----
    // 1) 10% discount, 2) minus 500
    double calculateTotal(double sum) {
        return Math.max(sum * 0.90 - 500, 0);
    }

    // ----- remove -----
    void removeItem(String item) { items.remove(item); }
}
