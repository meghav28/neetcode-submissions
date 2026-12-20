class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
      
        HashSet<Integer> set=new HashSet<>();
        int max=0;
        
        //add ele to hashset
        for(int i:nums){
            set.add(i);
        }
        
        for(int i:set){
            if(!set.contains(i-1)){
            int current = i;// start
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
