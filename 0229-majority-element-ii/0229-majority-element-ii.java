class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> freq = new HashMap<>();

        int threshold = nums.length / 3;

        for(int num : nums){
            if(ans.size() == 2){
                return ans;
            }
            freq.put(num, freq.getOrDefault(num, 0)+1);
            if(freq.get(num) > threshold){
                if(!ans.isEmpty() && ans.get(0) != num){
                    ans.add(num);
                }else if(ans.isEmpty()){
                    ans.add(num);
                }               
            }
        }

        return ans;
    }
}