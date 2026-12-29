class Solution {
    public int countTriplets(int[] arr) {
        int n = arr.length;
        int count = 0;

        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                int a = 0;
                int temp = i;
                while(temp < j){
                    a ^= arr[temp];
                    temp++;
                }
                for(int k = j; k < n; k++){
                    int b = 0;
                    int tempj = j;
                    while(tempj <= k){
                        b ^= arr[tempj]; 
                        tempj++;
                    }
                    if(a == b) count++;
                }
            }
        }   
        return count;
    }
}