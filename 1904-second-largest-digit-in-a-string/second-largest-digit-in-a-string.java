class Solution {
    public int secondHighest(String s) {
        int found = 0;

        for (int d = 9; d >= 0; d--) {
            boolean present = false;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) - '0' == d) {
                    present = true;
                    break;
                }
            }
            if (present && ++found == 2) return d;
        }
        return -1;
    }
}