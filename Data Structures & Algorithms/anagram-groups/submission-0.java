class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        // group string that contains the exact same characters as 
        // another string.
    
   List<List<String>> result = new ArrayList<>();

HashMap<String,List<String>> map = new HashMap<>();
// sortig it 
for(String s: strs){
    char[] chars = s.toCharArray();
    Arrays.sort(chars);
    String key = new String(chars);
// if the key doesn't exit  create a new list
if(!map.containsKey(key)){
    map.put(key,new ArrayList<>());
}

// adding the it to the original word to the list 
map.get(key).add(s);
}
return new ArrayList<>(map.values());
}



/**

shoretly what Have been done here 

wanted to group string who has the same character 

Created a hash map since we gonna use the key to map to strings with the same characters in it 
** first sort it 
** then count the frequency 
** map the key towards it
** then put it in the list if its emoty add it
** return  






**/
        
    

    


    
}
