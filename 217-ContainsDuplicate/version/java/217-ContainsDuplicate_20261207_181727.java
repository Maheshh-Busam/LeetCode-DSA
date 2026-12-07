// Last updated: 12/7/2026, 6:17:27 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4
5        for(int num : nums){
6            map.put(num, map.getOrDefault(num, 0) + 1);
7        }
8
9        for(int num : nums){
10            if(map.get(num) > 1){
11                return true;
12            }
13        }
14        return false;
15    }
16}