
class Solution {
    public int rotatedDigits(int n) {
        int count = 0;

        for (int i = 1; i <= n; i++) {
            if (isGood(i)) {
                count++;
            }
        }

        return count;
    }

    boolean isGood(int num) {
        int temp = num;
        boolean changed = false;

        while (temp > 0) {
            int digit = temp % 10;

            if (digit == 3 || digit == 4 || digit == 7) {
                return false;
            }

            if (digit == 2 || digit == 5 || digit == 6 || digit == 9) {
                changed = true;
            }

            temp /= 10;
        }

        return changed;
    }
}
