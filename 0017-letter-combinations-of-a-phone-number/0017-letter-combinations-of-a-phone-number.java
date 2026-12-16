
class Solution {
    public List<String> letterCombinations(String s) {
        List<String> ans = new ArrayList<>();

        if (s.length() == 0) return ans;

        Map<Character, String> mp = new HashMap<>();

        mp.put('2', "abc");
        mp.put('3', "def");
        mp.put('4', "ghi");
        mp.put('5', "jkl");
        mp.put('6', "mno");
        mp.put('7', "pqrs");
        mp.put('8', "tuv");
        mp.put('9', "wxyz");

        solve(0, s, "", mp, ans);

        return ans;
    }

    void solve(int index, String s, String temp,
               Map<Character, String> mp, List<String> ans) {

        if (index >= s.length()) {
            ans.add(temp);
            return;
        }

        char ch = s.charAt(index);
        String str = mp.get(ch);

        for (int i = 0; i < str.length(); i++) {
            temp += str.charAt(i);

            solve(index + 1, s, temp, mp, ans);

            temp = temp.substring(0, temp.length() - 1);
        }
    }
}
