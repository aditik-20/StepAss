import java.util.*;

class WebsiteAnalytics {

    private HashMap<String, Integer> pageViews = new HashMap<>();
    private HashMap<String, Set<String>> uniqueUsers = new HashMap<>();
    private HashMap<String, Integer> sourceCount = new HashMap<>();

    public void processEvent(String url, String userId, String source) {

        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        uniqueUsers.putIfAbsent(url, new HashSet<>());
        uniqueUsers.get(url).add(userId);

        sourceCount.put(source, sourceCount.getOrDefault(source, 0) + 1);
    }

    public void showTopPages() {

        for (String page : pageViews.keySet()) {
            System.out.println(page + " " + pageViews.get(page));
        }
    }
}