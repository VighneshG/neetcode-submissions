class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {
            if(set.contains(num-1)){
                continue;
            }
            int current = num;
            int len = 1;
            while(set.contains(current+1)){
                current++;
                len++;
            }
            if(longest<len){
                longest = len;
            }
        }
        return longest;
    }
}
