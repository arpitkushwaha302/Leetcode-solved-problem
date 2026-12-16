
import java.util.*;

class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {

        Set<String> set = new HashSet<>();

        for (String word : banned) {
            set.add(word.toLowerCase());
        }

        paragraph = paragraph.toLowerCase();

        String[] words = paragraph.split("[^a-z]+");

        Map<String, Integer> map = new HashMap<>();

        String ans = "";
        int max = 0;

        for (String word : words) {

            if (word.isEmpty() || set.contains(word)) {
                continue;
            }

            int count = map.getOrDefault(word, 0) + 1;

            map.put(word, count);

            if (count > max) {
                max = count;
                ans = word;
            }
        }

        return ans;
    }
}

