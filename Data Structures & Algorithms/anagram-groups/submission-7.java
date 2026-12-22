class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        ArrayList<List<String>> list=new ArrayList<List<String>>();
        HashMap<String,List<String>> map=new HashMap<>();
        for(String s:strs){
            char[] ch=s.toCharArray();
            Arrays.sort(ch);
            String key =new String(ch);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<String>());
            }
            map.get(key).add(s);
        }
        for(Map.Entry<String,List<String>> e:map.entrySet()){
            list.add(e.getValue());
        }
         return list;
    }
}
