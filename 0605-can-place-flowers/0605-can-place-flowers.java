class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int planted = 0;
        for(int i = 0; i < flowerbed.length; i ++) {
            boolean isLastElement = i + 1 == flowerbed.length;
            boolean isBedEmpty = flowerbed[i] == 0;
            boolean isLeftEmpty = i == 0 ? true : flowerbed[i-1] == 0;
            boolean isRightEmpty = isLastElement ? true : flowerbed[i+1] == 0;
            if(isBedEmpty && isLeftEmpty && isRightEmpty) {
                flowerbed[i] = 1;
                planted ++;
            }
        }

        return planted >= n;
    }
}