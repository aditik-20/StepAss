import java.util.*;

class FlashSaleInventory {

    private HashMap<String, Integer> stock = new HashMap<>();
    private HashMap<String, Queue<Integer>> waiting = new HashMap<>();

    public void addProduct(String productId, int quantity) {
        stock.put(productId, quantity);
        waiting.put(productId, new LinkedList<>());
    }

    public int checkStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }

    public String purchaseItem(String productId, int userId) {

        int s = stock.getOrDefault(productId, 0);

        if (s > 0) {
            stock.put(productId, s - 1);
            return "Success";
        } else {
            waiting.get(productId).add(userId);
            return "Added to waiting list";
        }
    }
}