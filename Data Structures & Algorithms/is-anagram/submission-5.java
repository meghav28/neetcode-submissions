class Solution {
    public boolean isAnagram(String s, String t) {
       s = s.toLowerCase();
       t = t.toLowerCase();
       if (s.length() != t.length()) return false;
       int ch[] =new int[26];
       int ch1[]=new int[26];
       for(int i=0;i<s.length();i++){
        ch[s.charAt(i)-'a']++;
       }
       for(int i=0;i<t.length();i++){
        ch1[t.charAt(i)-'a']++;
       }
       if(Arrays.equals(ch,ch1)){
        return true;
       }
       return false;
    }
}
