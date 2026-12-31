import java.util.*;

class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {

        paragraph = paragraph.toLowerCase();

        paragraph = paragraph.replaceAll("[^a-z]", " ");

        HashSet<String> set = new HashSet<>();

        for (String word : banned) {
            set.add(word);
        }

        HashMap<String, Integer> map = new HashMap<>();

        String[] words = paragraph.split("\\s+");

        for (String word : words) {

            if (word.isEmpty() || set.contains(word)) {
                continue;
            }

            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        String ans = "";
        int max = 0;

        for (String word : map.keySet()) {

            if (map.get(word) > max) {
                max = map.get(word);
                ans = word;
            }
        }

        return ans;
    }
}