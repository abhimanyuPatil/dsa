class Solution {
    public String reverseWords(String s) {
        String[] wordArr = s.trim().split(" ");
        String result = "";
        for (int i = wordArr.length - 1; i >= 0; i--) {
            String word = wordArr[i];
            if(word.trim() == "") {
              continue;
            }
            boolean isLastWordToAdd = (i == 0);

            result = result + word;

            if (!isLastWordToAdd) {
                result = result + " ";
            }
        }

        return result;
    }
}