class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> result = new ArrayList();
        int max = candies[0];
        for(int i=0; i < candies.length; i++) {
            max = Math.max(candies[i], max);
        }

        for(int j=0; j<candies.length; j++){
            int maxCandies = candies[j] + extraCandies;
            if (maxCandies >= max) {
                result.add(j,true);
            } else {
                result.add(j,false);
            }
        }
        return result;
    }
}