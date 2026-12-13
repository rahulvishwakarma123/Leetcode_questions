class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();
        // a1 c1 e1
        // i
        int i = 0;
        while(i+1 < n){
            int charCode = (int)sb.charAt(i);
            int charReplacingNum = sb.charAt(i+1) - '0';
            System.out.print(charReplacingNum);
            char replacingChar = (char)(charCode + charReplacingNum);
            // char replacingChar = (char)charReplacingNum;
            sb.setCharAt(i+1, replacingChar);
            i = i+2;
        }
        
        return sb.toString();
    }
}