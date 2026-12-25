class Solution {
    public boolean isAnagram(String s, String t) {
/**
when two characters contains the same amount charcters with the same frequencty
// check if the length of both strings are equal 
 then check the frequency of each character 
 the compare the frquency of each character.

**/


int [] count = new int[26];


if(s.length() != t.length()){
    return false;
}
// okay character counting count it and put it in the index

for(int i =0; i< s.length(); i++){
    // for s = aab the count1 --> a=2 and then b=1 then 
    // t= baa a=2 anf b = 1 then finally count will be 0 if th
    // are anagrams
    count[s.charAt(i) - 'a']++;
    count[t.charAt(i)- 'a']--;
}
for(int num: count){
    if(num!=0){
        return false;
    }
}
return true;








    }
}
