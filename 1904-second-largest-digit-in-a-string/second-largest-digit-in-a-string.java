class Solution {
    public int secondHighest(String s) {
        
        int max = -1;
        int sMax = -1;
        for(char ch : s.toCharArray()){
            if(ch >= '0' && ch <= '9'){
                int temp  = ch-'0';

                if(temp > max){
                    sMax = max;
                    max = temp;
                }
                else if(temp > sMax && temp != max){
                    sMax = temp;
                }
            }
        }
        if(sMax == -1) return -1;
        return sMax; 
    }
}