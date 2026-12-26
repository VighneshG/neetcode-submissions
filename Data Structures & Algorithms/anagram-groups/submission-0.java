class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        Set<String> set = new HashSet<>();

        for (int i = 0; i < strs.length; i++) {
            String str = strs[i];
            if (set.contains(str)) {
                continue;
            } else {
                List<String> arr = new ArrayList<>();
                arr.add(str);
                set.add(str);
                for (int j = i+1; j < strs.length; j++) {
                    String pair = strs[j];
                    if (validAnagrams(str, pair)) {
                        arr.add(pair);
                        set.add(pair);
                    }
                }
                ans.add(arr);
            }
        }
        return ans;
    }

    private static boolean validAnagrams(String s, String t) {
        if (s.length() != t.length())
            return false;
        int[] chars = new int[26];
        for (int i = 0; i < s.length(); i++) {
            chars[s.charAt(i) - 'a']++;
            chars[t.charAt(i) - 'a']--;
        }
        for (int i = 0; i < 26; i++) {
            if (chars[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
