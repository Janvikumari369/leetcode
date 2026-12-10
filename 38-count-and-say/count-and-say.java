
class Solution {
    public String countAndSay(int n) {

        String s = "1";

        for (int i = 1; i < n; i++) {

            StringBuilder ans = new StringBuilder();

            int j = 0;

            while (j < s.length()) {

                char ch = s.charAt(j);
                int count = 0;

                while (j < s.length() && s.charAt(j) == ch) {
                    count++;
                    j++;
                }

                ans.append(count);
                ans.append(ch);
            }

            s = ans.toString();
        }

        return s;
    }
}
