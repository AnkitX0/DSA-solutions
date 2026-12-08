class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        
        prefix[0] = nums[0];

        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }
        
        long[] arr = new long[]{0, Long.MAX_VALUE};

        for(int i = 0; i < n; i++){
            long right = 0;

             if(i != n-1){
                right = prefix[n-1] - prefix[i];
                right = right / (n-(i+1));
            }

            long left = prefix[i] / (i+1);
            long val = Math.abs(left - right);

            if(val < arr[1]){
                arr[0] = i;
                arr[1] = val;
            }

        }
        return (int)arr[0];
    }
}