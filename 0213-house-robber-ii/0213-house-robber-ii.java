class Solution {
    public int rob(int[] nums) {
         int n=nums.length;
         if(n==1)return nums[0];
         if(n==2)return Math.max(nums[0],nums[1]);
        int best1[]= new int[n-1];
       
        best1[0]=nums[0];
        if(n>1)best1[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<n-1;i++){
            int a=nums[i]+best1[i-2];
            int b=best1[i-1];
            best1[i]=Math.max(a,b);
        }
       
        int best2[]=new int[n-1];
        best2[0]=nums[1];
        if(n>1)best2[1]=Math.max(nums[1],nums[2]);
         for(int i=3;i<n;i++){
            int a=nums[i]+best2[i-3];
            int b=best2[i-2];
            best2[i-1]=Math.max(a,b);
        }
        return Math.max(best1[n-2],best2[n-2]);
    }
}