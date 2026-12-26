class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] bulb = new int[101];

        for(int i : bulbs){
            bulb[i] += 1;
            bulb[i] %= 2;
        }

        List<Integer> result = new ArrayList<>();
        for(int i = 1; i < 101; i++){
            if(bulb[i] == 1) result.add(i);
        }
        return result;
    }
}