class Solution {

    public boolean isNumber(String s) {

        s = s.trim();

        boolean seenDigit = false;
        boolean seenDot = false;
        boolean seenExp = false;

        for(int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            // Case 1: Digit
            if(Character.isDigit(c)) {
                seenDigit = true;
            }

            // Case 2: Decimal point
            else if(c == '.') {

                if(seenDot || seenExp) {
                    return false;
                }

                seenDot = true;
            }

            // Case 3: Exponent
            else if(c == 'e' || c == 'E') {

                if(seenExp || !seenDigit) {
                    return false;
                }

                seenExp = true;
                seenDigit = false;
            }

            // Case 4: Positive or negative sign
            else if(c == '+' || c == '-') {

                if(i != 0 &&
                   s.charAt(i-1) != 'e' &&
                   s.charAt(i-1) != 'E') {

                    return false;
                }
            }

            // Any other character
            else {
                return false;
            }
        }

        return seenDigit;
    }
}