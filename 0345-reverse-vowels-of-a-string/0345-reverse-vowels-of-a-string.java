class Solution {
    public String reverseVowels(String s) {
        List<Character> vowels = List.of('a', 'e', 'i', 'o', 'u');
        List<Character> identifiedVowels = new ArrayList<>();
        for(char c : s.toCharArray()) {
            if(vowels.contains(Character.toLowerCase(c))){
                identifiedVowels.add(c);
            }
        }

        Collections.reverse(identifiedVowels);

        StringBuilder result = new StringBuilder(s);
        int replacedIndex = 0;
        for(int i = 0; i < result.length(); i++) {
            char character = result.charAt(i);
            if(vowels.contains(Character.toLowerCase(character))) {
                result.setCharAt(i, identifiedVowels.get(replacedIndex));
                replacedIndex++;
            }
        }

        return result.toString();
    }
}