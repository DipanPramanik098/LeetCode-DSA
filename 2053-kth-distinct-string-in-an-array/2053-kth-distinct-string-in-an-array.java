class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> mp = new HashMap<>();
        for (String str : arr) {
            mp.put(str, mp.getOrDefault(str, 0) + 1);
        }

        int s = 0;
        for (String str : arr) {
            if (mp.get(str) == 1) {
                s++;
            }
            if (k == s) {
                return str;
            }
        }
        return "";
    }
}