class Solution {
    public String removeDuplicates(String s) {
        return solve(s, "", 0);
    }

    String solve(String s, String temp, int i) {
        if (i >= s.length()) return temp;

        if (temp.length() == 0) {
            temp += s.charAt(i);
        }
        else if (s.charAt(i) == temp.charAt(temp.length() - 1)) {
            temp = temp.substring(0, temp.length() - 1);
        }
        else {
            temp += s.charAt(i);
        }

        return solve(s, temp, i + 1);
    }
}