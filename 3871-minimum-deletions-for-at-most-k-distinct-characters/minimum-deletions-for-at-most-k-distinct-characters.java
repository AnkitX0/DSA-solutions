class Solution {
    public int minDeletion(String s, int k) {
        
        TreeMap<Character, Integer> map = new TreeMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(map.values());
        int num = 0;
        while(pq.size() > k){
            num += pq.poll();
        }

        return num;
    }
}