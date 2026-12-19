class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;

        StringBuilder str = new StringBuilder();
        for(int i=0; i<n; i++){
            str.append(words[i]);
            if(str.toString().equals(s)) return true;

            int l = str.length();
            if(l>s.length())return false;

            
        }
        return false;
    }
}