class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb = new StringBuilder(s);

        for(int i = 0; i < s.length() - 1; i += 2) {

            int digit = s.charAt(i + 1) - '0';
            char prev = s.charAt(i);
            char shifted = (char) (prev + digit);

            sb.setCharAt(i + 1, shifted);
        }

        return sb.toString();
    }
}