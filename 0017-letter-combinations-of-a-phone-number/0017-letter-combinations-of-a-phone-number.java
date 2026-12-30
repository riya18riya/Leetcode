class Solution {
    public List<String> letterCombinations(String digits) {

        List<String> ans = new ArrayList<>();

        if (digits.length() == 0) return ans;

        HashMap<Character, String> map = new HashMap<>();

        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        combination(digits, 0, "", ans, map);

        return ans;
    }

    void combination(String digits, int index, String s, List<String> ans, HashMap<Character, String> map) {

        if (index == digits.length()) {
            ans.add(s);
            return;
        }

        String letters = map.get(digits.charAt(index));

        for (int i = 0; i < letters.length(); i++) {
            combination(digits, index + 1, s + letters.charAt(i), ans, map);
        }
    }
}