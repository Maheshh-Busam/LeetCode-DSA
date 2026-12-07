// Last updated: 12/7/2026, 6:27:39 PM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4        int[] result = new int[2];
5
6        for(int i = 0; i < nums.length; i++){
7            int diff = target - nums[i];
8
9            if(map.containsKey(diff)){
10                result[0] = map.get(diff);
11                result[1] = i;
12            }
13
14            map.put(nums[i], i);
15        }
16
17        return result;
18
19    }
20}