public class Test {
    static void check(String name, boolean ok) {
        System.out.println(name + ": " + (ok ? "OK" : "FAIL"));
    }
    public static void main(String[] args) {
        Product p = new Product("Book", new java.math.BigDecimal("2500"));
        check("price and currency", p.price.intValue() == 2500 && p.currencyCode.equals("KZT"));
        CartService c = new CartService();
        c.addItem("Book");
        c.removeItem("Book");
        check("add and remove", c.items.isEmpty());
        check("discount total", c.calculateTotal(10000) == 8500);
        check("order status", java.util.Arrays.toString(OrderStatus.values()).equals("[NEW, PAID, SHIPPED]"));
    }
}
