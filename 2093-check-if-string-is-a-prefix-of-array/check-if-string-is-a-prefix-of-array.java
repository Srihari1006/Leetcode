class Solution {
    public boolean isPrefixString(String s, String[] w) {
        // boolean a = false;
        StringBuilder ans = new StringBuilder();
        for(String str : w){
            ans.append(str);
            if(ans.toString().equals(s)) return true;
            if(ans.length() > s.length()) return false;
        }
        return false;
    }
}