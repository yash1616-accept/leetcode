class Solution {
    public int maxProduct(int[] nums) {
        int prefix=1;
        int suffix=1;
        int n=nums.length;
        int maxprd=Integer.MIN_VALUE;
        for(int i =0;i<n;i++){
            if(suffix==0)suffix=1;
            if(prefix==0)prefix=1;
           prefix*=nums[i];
           suffix*=nums[n-i-1];
           maxprd=Math.max(maxprd,Math.max(prefix,suffix));

        }
        return maxprd;
    }
}