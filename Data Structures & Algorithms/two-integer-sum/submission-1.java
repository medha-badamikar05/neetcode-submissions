class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> existingNums = new HashMap<>();

        for(int i=0;i<nums.length;i++) {
            System.out.println("loop at : " + i);
            int rem = target - nums[i];
            if(existingNums.containsKey(rem)) {
                return new int[] {existingNums.get(rem), i};
            }
            existingNums.put(nums[i], i);
        }
        return new int[0];
    }
}
