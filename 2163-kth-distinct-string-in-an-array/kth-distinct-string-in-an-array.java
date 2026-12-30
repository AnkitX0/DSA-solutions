class Solution {
    public String kthDistinct(String[] arr, int k) {

        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();

        for(String str : arr){
            map.put(str, map.getOrDefault(str, 0) + 1);
        }
        List<String> list = new ArrayList<>();
        for(String str : map.keySet()){
            if(map.get(str) == 1) list.add(str);
        }
        if(list.size() < k) return "";

        return list.get(k-1);
   }
}