class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);
        int fuel = startFuel;
        int step = 0;
        int prevPosition = 0;

        for(int i = 0; i <= stations.length; i++){    
            int position = (i== stations.length) ? target : stations[i][0];

            fuel -= position - prevPosition;

            while(fuel < 0){
                if(pq.isEmpty()) return -1;

                fuel += pq.poll();
                step++;
            }

            if(i < stations.length) pq.add(stations[i][1]);
            prevPosition = position;
        }
        return step;
        
    }
}