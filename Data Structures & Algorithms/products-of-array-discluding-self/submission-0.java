class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        int prefixstart=1;
        int suffixstart=1;
        for(int i=0;i<nums.length;i++){
            ans[i]=prefixstart;
            prefixstart*=nums[i];  
        }
        for(int j=n-1;j>=0;j--){
            ans[j]=ans[j]*suffixstart;
            suffixstart*= nums[j];
        }
        return ans;


    }
}  
