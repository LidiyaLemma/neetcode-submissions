
class Solution {
    public boolean hasDuplicate(int[] nums) {
        /** returns true if array has a duplicate value and 
        // false if not
        // compare the value with current hashset if not add to 
        the hashset if not and already exist return true(Duplicate found )
        **/

        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++){
            if(set.contains(nums[i])){
                return true;
            }
            else {
                set.add(nums[i]);
            }
        }

        return false;









        
    }
}