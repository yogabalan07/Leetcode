class Solution {
    public int missingNumber(int[] nums) {
        int s=nums.length;
        int count=0;
        for(int i=0;i<s;i++){
            count+=nums[i];

        }
        int j=s*(s+1)/2;
        return (j-count);
        
    }
}