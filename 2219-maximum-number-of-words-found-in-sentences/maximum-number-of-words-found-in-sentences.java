class Solution {
    public int mostWordsFound(String[] sentences) {
        
        int num = 0;
        for(String str : sentences){
            String[] arr = str.split(" ");
            num = Math.max(num, arr.length);
        }
        return num;
    }
}