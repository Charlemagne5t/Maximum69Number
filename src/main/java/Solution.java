class Solution {
    public int maximum69Number (int num) {
        char[] digits = String.valueOf(num).toCharArray();
        boolean used = false;
        for(int i = 0; i < digits.length; i++) {
            if(!used && digits[i] == '6') {
                used = true;
                digits[i] = '9';
            }
        }

        return Integer.parseInt(String.valueOf(digits)) ;
    }
}