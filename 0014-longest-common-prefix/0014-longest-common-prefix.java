class Solution {
    public String longestCommonPrefix(String[] strs) {

        StringBuilder ans = new StringBuilder();

        Arrays.sort(strs);

        char[] first = strs[0].toCharArray();  //first string
        char[] last = strs[strs.length-1].toCharArray();  //last string

        for(int i = 0; i < first.length; i++){  //compare

            if(first[i] != last[i]){
                break;
            }
            else{
                ans.append(first[i]); 
            }
        }
        return ans.toString();
    }
}