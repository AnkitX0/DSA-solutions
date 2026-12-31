class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        if(n == 0) return 0;

        int[][] car = new int[n][2];

        for(int i = 0;i < n; i++){
            car[i][0] = position[i];
            car[i][1] = speed[i];
        }

        Arrays.sort(car, ((a, b) -> b[0] - a[0]));

        int fleet = 1;
        float maxSpeed = (float) (target - car[0][0]) / car[0][1];

        for(int i = 1; i < n; i++){
            float curSpeed =(float) (target - car[i][0]) / car[i][1] ;
            if( curSpeed <= maxSpeed) continue;
            maxSpeed = curSpeed;
            fleet++;

        }
        return fleet;
    }
}