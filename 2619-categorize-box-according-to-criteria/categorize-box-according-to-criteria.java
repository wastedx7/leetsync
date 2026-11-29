class Solution {
    private static final int BULKY_DIMENSION = 10000;
    private static final int BULKY_VOLUME = 1000000000;
    private static final int HEAVY_MASS = 100;

    public String categorizeBox(int length, int width, int height, int mass) {
        long volume = length * width * (long)height;
        boolean isBulky = 
            (length >= BULKY_DIMENSION) ||
            (width >= BULKY_DIMENSION) ||
            (height >= BULKY_DIMENSION) ||
            (volume >= BULKY_VOLUME);
        boolean isHeavy = (mass >= HEAVY_MASS);

        if(isBulky && isHeavy) return "Both";
        if(isBulky) return "Bulky";
        if(isHeavy) return "Heavy";
        return "Neither";
    }
}