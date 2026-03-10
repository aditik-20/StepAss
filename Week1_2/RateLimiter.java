import java.util.*;

class RateLimiter {

    class Bucket {
        int tokens;
        long lastTime;

        Bucket(int tokens) {
            this.tokens = tokens;
            this.lastTime = System.currentTimeMillis();
        }
    }

    private HashMap<String, Bucket> clients = new HashMap<>();
    private int limit = 1000;

    public boolean checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId, new Bucket(limit));
        Bucket b = clients.get(clientId);

        if (b.tokens > 0) {
            b.tokens--;
            return true;
        }

        return false;
    }
}