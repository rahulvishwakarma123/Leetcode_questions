class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            map.put(nums[i], i);
        }

        for(int i = 0; i < operations.length; i++){
            int[] curr = operations[i];
            if(map.containsKey(curr[0])){
                nums[map.get(curr[0])] = curr[1];
                map.put(curr[1], map.get(curr[0]));
                map.remove(curr[0]);
            }
        }

        return nums;
    }
}