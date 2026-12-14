class Solution {
    public boolean isAnagram(String s, String t) {
          if(s.length() != t.length()) return false;
          HashMap<Character,Integer> map = new HashMap<>();
         // HashMap<Character,Integer> map2 = new HashMap<>();
          for(int i=0; i<s.length(); i++) {
             map.put(s.charAt(i), map.getOrDefault(s.charAt(i),0)+1);
          }
          
          for(int j=0; j<s.length(); j++) {
            if(!map.containsKey(t.charAt(j)) || map.get(t.charAt(j))==0){
                 return false;
            }

          map.put(t.charAt(j), map.get(t.charAt(j))-1);
          }
        return true;
    }
}