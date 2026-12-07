// Last updated: 12/7/2026, 6:20:06 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashSet<Integer> set = new HashSet<>();
4
5        for(int num : nums){
6            if(!set.add(num)){
7                return true;
8            }
9        }
10        return false;
11        
12    }
13}