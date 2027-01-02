class Solution {
    public int secondHighest(String s) {
        boolean seen = false;

        for (char digit : "9876543210".toCharArray()) {
            if (s.indexOf(digit) >= 0) {
                if (seen) {
                    return digit - '0';
                }
                seen = true;
            }
        }

        return -1;
    }
}
