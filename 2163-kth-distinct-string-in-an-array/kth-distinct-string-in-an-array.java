class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashSet<String> set = new HashSet<>();
        List<String> list = new ArrayList<>();

        for(String str : arr){
            if(set.contains(str)){
                if (list.contains(str)) list.remove(str);
            }
            else {
                set.add(str);
                list.add(str);
            }
        }
        System.out.println(list);
        if(list.size() < k) return "";

        return list.get(k-1);
   }
}