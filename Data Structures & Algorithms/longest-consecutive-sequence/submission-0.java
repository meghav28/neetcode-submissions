class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        int start =0;
        int arr[]=new int[nums.length];
        HashSet<Integer> set=new HashSet<>();
        int max=0;
        
        
        for(int i:nums){
            set.add(i);
        }
        
        for(int i:set){
            if(!set.contains(i-1)){
            int current = i;
               int length=1;
               
                while(set.contains(current+1)){
                   current++;
                   length++;         
                }
                 max=Math.max(length,max);
            }
        }
        return max;
        

    }
}
