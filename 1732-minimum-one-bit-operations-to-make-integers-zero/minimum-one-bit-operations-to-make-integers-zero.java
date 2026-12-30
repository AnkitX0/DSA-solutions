class Solution {
    public int minimumOneBitOperations(int n) {
        int arr[] = new int[31];

        arr[30] = findStep(30, arr);
        int step = 0;
        boolean sign = true;
        for(int i = 30; i >= 0; i--){
            if(((1 << i) & n) == 0) continue;

            if(sign){
                step += arr[i];
            }
            else{
                step -= arr[i];
            }
            sign = !sign;
        }
        return step;
    }

    int findStep(int i, int[] arr){
        if(i <= 0) return 1;
        arr[i-1] = findStep(i-1, arr);
        return 2*arr[i-1]+1;
    }
}