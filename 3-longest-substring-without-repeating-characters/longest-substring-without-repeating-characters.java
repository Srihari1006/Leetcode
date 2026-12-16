class Solution {
    public int lengthOfLongestSubstring(String s) {
       int l = 0;
       int max = 0;
       HashMap<Character,Integer> map = new HashMap<>();
       for(int i = 0;i<s.length();i++){
            char c = s.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);
            while(map.get(c)>1){
                char left = s.charAt(l);
                map.put(left,map.get(left)-1);
                l++;
            }
            max = Math.max(i-l+1,max);
       }
       return max;
    }
    
}