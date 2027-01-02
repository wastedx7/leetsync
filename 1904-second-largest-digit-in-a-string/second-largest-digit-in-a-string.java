class Solution {
    public int secondHighest(String s) {
        int max1 = -1;
        int max2 = -1;

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(Character.isLetter(c)){
                continue;
            } else {
                if((c - '0') > max1){
                    max2 = max1;
                    max1 = (c - '0');
                } else if((c - '0') < max1 && (c - '0') > max2){
                    max2 = (c - '0');
                }
            }
        }
        System.out.print(max1 + "___" + max2);
        return max2;
    }
}