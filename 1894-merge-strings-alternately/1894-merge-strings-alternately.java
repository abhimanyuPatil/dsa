class Solution {
    public String mergeAlternately(String word1, String word2) {
        int word1Len = word1.length();
        int word2Len = word2.length();
        int minLength = Math.min(word1Len, word2Len);

        String str = "";
        for(int i = 0; i < minLength; i++) {
            str += word1.charAt(i);
            str += word2.charAt(i);
        }

        if(word1Len < word2Len) {
            str += word2.substring(minLength);
        }else{
            str += word1.substring(minLength);
        }

        return str;
    }
}