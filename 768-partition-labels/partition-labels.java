class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> list = new ArrayList<>();
        HashMap<Character, int[]> map = new HashMap<>();
        int n = s.length();

        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(!map.containsKey(ch)){
                int temp[] = new int[2];
                temp[0] = i;
                temp[1] = i;
                map.put(ch, temp);
            }
            else{
                int temp[] = map.get(ch);
                temp[1] = i;
                map.put(ch, temp);
            }
        }
        int start = 0;
        int end = map.get(s.charAt(0))[1];

        for(int i = 0; i < n; i++){
            int temp[] = map.get(s.charAt(i));
            if(end < temp[1]){
                end = temp[1];
            }
            if(end == i){
                list.add(end - start +1);
                start = i+1;
            }
        }
        return list;
    }
}