class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for(String s : arr){
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        Set<String> set = new LinkedHashSet<>();
        for(String s : arr){
            if(map.get(s) == 1){
                set.add(s);
            }
        }
        if(set.size() < k) return "";
        int count = 0;
        for(String s : set){
            count++;
            if(count == k){
                return s;
            }
        }
        return "";
    }
}