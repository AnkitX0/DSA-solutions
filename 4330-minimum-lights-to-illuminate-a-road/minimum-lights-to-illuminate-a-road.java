class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        boolean[] illu = new boolean [n];
        int diff[] = new int[n + 1];

        for(int i = 0; i < n; i++){
            int v = lights[i];
            if(v > 0){
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                
                diff[l]++;
                diff[r + 1]--;
            }
        }

        int curr = 0;
        for (int i = 0; i < n; i++){
            curr += diff[i];
            illu[i] = curr > 0;
        }

        
        int start = 0;
        int count = 0;
        while(start < n){
            if(!illu[start]){
                count++;
                start +=2;
            }
            start++;
        }

        return count;
    }
}