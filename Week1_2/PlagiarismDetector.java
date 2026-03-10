import java.util.*;

class PlagiarismDetector {

    private HashMap<String, Set<String>> index = new HashMap<>();

    public void addDocument(String docId, String text) {

        String[] words = text.split(" ");

        for (int i = 0; i < words.length - 4; i++) {

            String gram = words[i] + " " + words[i+1] + " " + words[i+2] + " " + words[i+3] + " " + words[i+4];

            index.putIfAbsent(gram, new HashSet<>());
            index.get(gram).add(docId);
        }
    }

    public int checkSimilarity(String text) {

        String[] words = text.split(" ");
        int match = 0;

        for (int i = 0; i < words.length - 4; i++) {

            String gram = words[i] + " " + words[i+1] + " " + words[i+2] + " " + words[i+3] + " " + words[i+4];

            if (index.containsKey(gram))
                match++;
        }

        return match;
    }
}