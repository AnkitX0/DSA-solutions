class Solution {
    public int countTriplets(int[] arr) {
        int n = arr.length;
        int count = 0;
        int[] zor = new int[n];
        zor[0] = arr[0];
        for(int i = 1; i < n; i++){
            zor[i] = zor[i-1]^arr[i];
        }

        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                for(int k = j; k < n; k++){
                    
                    int a = zor[j - 1] ^ (i > 0 ? zor[i-1] : 0);
                    int b = zor[k] ^ zor[j-1];
                    if(a == b) count++;
                }
            }
        }   
        return count;
    }
}