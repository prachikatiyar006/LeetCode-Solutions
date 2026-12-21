
class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        paragraph = paragraph.toLowerCase();
        paragraph = paragraph.replaceAll("[^a-z]", " ");
        String[] words = paragraph.split(" ");

        HashMap<String, Integer> map = new HashMap<>();
        for (String word : words) {
            if (word.length() == 0) {
                continue;
            }
            boolean isBanned = false;
            for (int i = 0; i < banned.length; i++) {
                if (word.equals(banned[i])) {
                    isBanned = true;
                    break;
                }
            }
            if (!isBanned) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }
        int max = 0;
        String ans = "";
        for (String word : map.keySet()) {
            if (map.get(word) > max) {
                max = map.get(word);
                ans = word;
            }
        }
        return ans;
    }
}
