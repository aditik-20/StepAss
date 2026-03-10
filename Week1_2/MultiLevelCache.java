import java.util.*;

class MultiLevelCache {

    private LinkedHashMap<String, String> L1 = new LinkedHashMap<>(10000, 0.75f, true);
    private HashMap<String, String> L2 = new HashMap<>();
    private HashMap<String, String> L3 = new HashMap<>();

    public String getVideo(String id) {

        if (L1.containsKey(id))
            return L1.get(id);

        if (L2.containsKey(id)) {
            String data = L2.get(id);
            L1.put(id, data);
            return data;
        }

        String data = L3.get(id);
        L2.put(id, data);
        return data;
    }
}