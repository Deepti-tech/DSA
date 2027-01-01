class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> ans = new ArrayList<>();
        int count1=0, count2=0, e1=0, e2=1;

        for(int num : nums){
            if (num == e1) {
                count1++;
            } else if (num == e2) {
                count2++;
            } else if (count1 == 0) {
                e1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                e2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        count1=0; count2=0;
        for (int num : nums) {
            if (num == e1) {
                count1++;
            } else if (num == e2) {
                count2++;
            }
        }

        if (count1 > nums.length / 3) {
            ans.add(e1);
        }

        if (count2 > nums.length / 3) {
            ans.add(e2);
        }
        return ans;
    }
}