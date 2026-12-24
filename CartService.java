import java.util.*;

public class CartService {
    List<String> items = new ArrayList<>();

    // add
    void addItem(String item) { items.add(item); }

    // ----- total -----
    double calculateTotal(double sum) {
        return sum;
    }

    // ----- remove -----
    void removeItem(String item) { items.remove(item); }
}
