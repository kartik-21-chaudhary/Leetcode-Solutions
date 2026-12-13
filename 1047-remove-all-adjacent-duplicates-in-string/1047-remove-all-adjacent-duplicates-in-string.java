class Solution {
    public String removeDuplicates(String s) {
        StringBuilder str = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char start = s.charAt(i);
            int end = str.length()-1;
            if (str.length() > 0 && str.charAt(end) == start){
                str.deleteCharAt(end);
            }else{
            str.append(start);
            }
        }
        return str.toString();
    }
}