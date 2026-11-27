package B;

import java.util.*;

public class b {

    public static final class Inventory {
        private final Map<Integer, Integer> stock = new HashMap<>();

        public void addItem(int item, int amount) {
            stock.put(item, amount);
        }

        public String sell(int item, int quantity) {
            int available = stock.getOrDefault(item, 0);

            if (available >= quantity) {
                int remaining = available - quantity;
                stock.put(item, remaining);
                return String.valueOf(remaining);
            } else {
                return "REJECTED";
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int item = sc.nextInt();
            int amount = sc.nextInt();

            inventory.addItem(item, amount);
        }

        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            int item = sc.nextInt();
            int quantity = sc.nextInt();

            System.out.println(inventory.sell(item, quantity));
        }
    }
}