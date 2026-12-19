class Solution {
    public boolean isPrefixString(String s, String[] words) {

        if(s.length() < words[0].length()) return false;
        StringBuilder sb = new StringBuilder("");

        for(int i = 0 ; i < words.length && sb.length() < s.length(); i ++)  {
            sb.append(words[i]);
        } 

        return s.equals(sb.toString());
    }
}