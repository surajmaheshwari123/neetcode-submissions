class Solution {
    public boolean isPalindrome(String s) {
        int i=0;
        int j=s.length()-1;
        while(i<j){
              if (!Character.isLetterOrDigit(s.charAt(i))) {
        i++;
        continue;
    }

    if (!Character.isLetterOrDigit(s.charAt(j))) {
        j--;
        continue;
    }
            char word1 = Character.toLowerCase(s.charAt(i));
            char word2 = Character.toLowerCase(s.charAt(j));
            if( word1 == word2) {
                i++;
                j--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}
