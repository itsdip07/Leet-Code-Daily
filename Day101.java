class Solution {
    public int secondHighest(String s) {
        int max1 = -1;
        int max2 = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int d = ch - '0';
                if (d > max1) {
                    max2 = max1;
                    max1 = d;
                } else if (d < max1 && d > max2) {
                    max2 = d;
                }
            }
        }

        return max2;
    }
}
