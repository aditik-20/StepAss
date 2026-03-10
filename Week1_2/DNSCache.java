import java.util.*;

class DNSCache {

    class DNSEntry {
        String ip;
        long expiry;

        DNSEntry(String ip, long ttl) {
            this.ip = ip;
            this.expiry = System.currentTimeMillis() + ttl;
        }
    }

    private HashMap<String, DNSEntry> cache = new HashMap<>();
    private int hit = 0;
    private int miss = 0;

    public String resolve(String domain) {

        if (cache.containsKey(domain)) {
            DNSEntry e = cache.get(domain);

            if (System.currentTimeMillis() < e.expiry) {
                hit++;
                return e.ip;
            }
        }

        miss++;
        String ip = "172.0.0." + new Random().nextInt(255);
        cache.put(domain, new DNSEntry(ip, 5000));
        return ip;
    }

    public void getStats() {
        System.out.println("Hits: " + hit + " Miss: " + miss);
    }
}