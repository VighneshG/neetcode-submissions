class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // find frequency of each
        Map<Integer, Integer> map = new HashMap<>();
        for(int num: nums){
            if(map.containsKey(num)){
                map.put(num, map.get(num)+1);
            } else{
                map.put(num, 1);
            }
        }
        
        int[] top = map.entrySet().stream().sorted((a,b)->Integer.compare(b.getValue(), a.getValue())).limit(k).map(Map.Entry::getKey).mapToInt(Integer::intValue).toArray();
        return top;
    }
}
