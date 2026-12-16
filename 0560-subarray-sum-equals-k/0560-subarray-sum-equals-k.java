class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int[] prefixSum = new int[nums.length];
        HashMap<Integer, Integer> freq = new HashMap<>();
        prefixSum[0] = nums[0];

        for(int i=1; i<nums.length; i++){
            prefixSum[i] = prefixSum[i-1] + nums[i];
        }

        for(int i=0; i<nums.length; i++){
            if(prefixSum[i] == k){
                count++;
            }
            int req = prefixSum[i] - k;
            count += freq.getOrDefault(req, 0);
            freq.put(prefixSum[i], freq.getOrDefault(prefixSum[i], 0) +1);
        }
        return count;
    }
}