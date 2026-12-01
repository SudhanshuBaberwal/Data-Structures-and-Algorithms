class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count=words.length;
        int bit=0;
        for(char character:allowed.toCharArray()){
            bit=bit | 1<< character-'a';
        }
        for(String w:words){
            for(char l:w.toCharArray()){
                if((bit & (1<< l-'a'))==0){
                    count--;
                    break;
                }
            }
        }
        return count;
    }
}