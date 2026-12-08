class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        String first = strs[0];

        for(int i = 0; i < first.length(); i++) {
            for(int j = 0; j < strs.length; j++) {
                String str = strs[j];

                if(str.length() == i || first.charAt(i) != str.charAt(i)) {
                    return first.substring(0, i);
                }
            }
        }

        return first;
    }
}