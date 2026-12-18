class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            String currentWord = strs[i];

            String sortedString = sort(currentWord);

            if (map.containsKey(sortedString)) {
                List<String> stringList = map.get(sortedString);
                stringList.add(currentWord);
            } else {
                List<String> newList = new ArrayList<>();
                newList.add(currentWord);
                map.put(sortedString, newList);
            }
        }

        return convert(map);
    }

    public List<List<String>> convert(HashMap<String, List<String>> map) {
        return new ArrayList<>(map.values());
    }

    public String sort(String string) {
        char[] charCurr = string.toCharArray();

        Arrays.sort(charCurr);

        return String.valueOf(charCurr);
    }
}


//Initial Thoughts:
// we could use a hashmap for this and add a sorted word as the key and add the rest in a list as the value for the key
// when we compare we get key and then compare sorted current word to it and if it matches then we add if not already added to that
// This will give us O n since we will only have one loop and hashmap has O 1 lookup for an array of length n
// Needs better time complexity on redo tho my solution doesnt meet it 