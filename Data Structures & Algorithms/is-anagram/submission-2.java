class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int[] ch1 = new int[26];
        int[] ch2 = new int[26];
        for(int i=0;i<s.length();i++){
             char cd = s.charAt(i);
             ch1[cd-'a']++;
        }
            for(int i=0;i<t.length();i++){
             char ab = t.charAt(i);
             ch2[ab-'a']++;
        }
        
        
        if(Arrays.equals(ch1,ch2)){
            return true;
        }else{
            return false;
        }

    }
}
