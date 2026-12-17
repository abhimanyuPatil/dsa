class Solution {
    private boolean isVowel(char c){
        List<Character> vowels = List.of('a', 'e', 'i', 'o', 'u');
        return vowels.contains(Character.toLowerCase(c));
    }
    
    public String reverseVowels(String s) {

        int rightIndex = s.length() - 1;
        StringBuilder result = new StringBuilder(s);
        for(int i = 0; i < s.length(); i++){

          if(isVowel(s.charAt(i))){
            System.out.println("Is vowel::" + s.charAt(i));
            while (!isVowel(s.charAt(rightIndex))){
                rightIndex --;
            }
            result.setCharAt(i, s.charAt(rightIndex));
            rightIndex --;
          } else {
            result.setCharAt(i, s.charAt(i));
          }
        }
        System.out.print(result);
        return result.toString();
    }
}