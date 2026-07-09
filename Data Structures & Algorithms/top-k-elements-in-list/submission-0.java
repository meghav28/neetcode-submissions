class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int res[]=new int[k];
        HashMap<Integer,Integer> map=new HashMap<>();
        
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        List<Integer>[] bucket = new List[nums.length+1];// list type ka array
        // bucket sort -> frequency as index
        // 1st intilaze each array position which is list with a empty list

        for(int i=0;i<bucket.length;i++){
            bucket[i]=new ArrayList<>();
        }

        for(int i:map.keySet()){
            bucket[map.get(i)].add(i);
        }

        List<Integer> temp = new ArrayList<>();

         for(int i=bucket.length-1;i>=0;i--){
            List<Integer> list = bucket[i];
            for(int j:list){
                temp.add(j);


            }
         }while(k-->0){
            res[k]=temp.get(k);

         }
         return res;
        }
    }

