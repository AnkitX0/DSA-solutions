class Solution {
    public int bulbSwitch(int n) {
        if(n <= 1) return n;

        int count = 1;
        for(int i = 2; i <= n; i++){
            int st = (int)Math.sqrt(i);
            if(st*st == i) count++;
        }
        return count;
    }

}