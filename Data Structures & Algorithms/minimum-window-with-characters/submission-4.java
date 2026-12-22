

class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) return "";

        HashMap<Character, Integer> hm = new HashMap<>();
        for (char c : t.toCharArray()) {
            hm.put(c, hm.getOrDefault(c, 0) + 1);
        }

        int missing = t.length();
        int i = 0;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;

        for (int j = 0; j < s.length(); j++) {
            char right = s.charAt(j);
            if (hm.containsKey(right)) {
                if (hm.get(right) > 0) {
                    missing--;
                }
                hm.put(right, hm.get(right) - 1);
            }

            while (missing == 0) {
                if (j - i + 1 < bestLen) {
                    bestLen = j - i + 1;
                    bestStart = i;
                }

                char left = s.charAt(i);
                if (hm.containsKey(left)) {
                    hm.put(left, hm.get(left) + 1);
                    if (hm.get(left) > 0) {
                        missing++;
                    }
                }
                i++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}