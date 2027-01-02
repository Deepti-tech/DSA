class Solution {
    public void sortColors(int[] nums) {
        int[] freq = new int[3];

        for(int num : nums){
            freq[num]++;
        }
        int j=0;
        for(int i=0; i<=2; i++){
            int frqncy = freq[i];
            while(frqncy > 0){
                nums[j++] = i;
                frqncy--;
            }
        }
    }
}