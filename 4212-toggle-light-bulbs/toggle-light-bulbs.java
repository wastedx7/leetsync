class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        boolean[] arr = new boolean[101];
        for(int x : bulbs) arr[x] = !arr[x];

        for(int i=0; i<101; i++){
            if(arr[i]) ans.add(i);
        }

        return ans;
    }
}