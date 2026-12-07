class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for(String word : strs){
            char[] arr = word.toCharArray(); //string to array converted
            Arrays.sort(arr); // array sorted
            String key = new String(arr); //array to string converted

            if(map.containsKey(key)){
                map.get(key).add(word); //key matched then add current word add to previous list
            }
            else{
                List<String> list = new ArrayList<>();
                list.add(word);
                map.put(key,list);
            }
        }
        return new ArrayList<>(map.values()); // [["",""] , [""]]
        //return map.values(); WRONG
    }
}