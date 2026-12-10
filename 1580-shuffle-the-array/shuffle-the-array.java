class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] res = new int[2*n];
        int i = 0;
        int j = n;
        for(int c=0; c<2*n; c+=2){
            res[c] = nums[i++];
            res[c+1] = nums[j++];
        }
        return res;
    }
}