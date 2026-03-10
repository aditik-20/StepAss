import java.util.*;

class AutoCompleteSystem {

    private HashMap<String, Integer> queries = new HashMap<>();

    public void addQuery(String q) {
        queries.put(q, queries.getOrDefault(q, 0) + 1);
    }

    public List<String> search(String prefix) {

        List<String> res = new ArrayList<>();

        for (String q : queries.keySet()) {
            if (q.startsWith(prefix))
                res.add(q);
        }

        return res;
    }
}