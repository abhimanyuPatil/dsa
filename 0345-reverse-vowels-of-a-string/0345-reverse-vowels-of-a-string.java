class Solution {
    private boolean isVowel(char c){
        return switch(c) {
            case 'a', 'e', 'i', 'o', 'u', 'A', 'I', 'E', 'O', 'U' -> true;
            default -> false;
        };
    }

    public String reverseVowels(String s) {
        char[] charArr = s.toCharArray();
        int leftIndex = 0;
        int rightIndex = s.length() - 1;

        while(leftIndex < rightIndex) {
            if(!isVowel(charArr[leftIndex])) {
                leftIndex++;
                continue;
            }

            if(!isVowel(charArr[rightIndex])){
                rightIndex--;
                continue;
            }

            char tempLeft = charArr[leftIndex];

            charArr[leftIndex] = charArr[rightIndex];
            charArr[rightIndex] = tempLeft;
            
            leftIndex++;
            rightIndex--;
        }

        return new String(charArr);

    }
}