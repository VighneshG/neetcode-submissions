class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> ans = new HashMap<>();

        for(String str: strs){
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if(ans.containsKey(key)){
                ans.get(key).add(str);
            } else {
                List<String> arr = new ArrayList<>();
                arr.add(str);
                ans.put(key, arr);
            }
        }
        return new ArrayList<>(ans.values());
    }
}
