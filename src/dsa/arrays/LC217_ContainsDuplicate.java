// Time Complexity: O(n) average — single pass over nums with O(1) average HashSet operations
// Space Complexity: O(n) — worst case stores all n elements when there are no duplicates
package dsa.arrays;
import java.util.HashSet;
import java.util.Set;
public class LC217_ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for(int num:nums){
            if(s.contains(num)){
                return true;
            }
            s.add(num);
        }
        return false;
    }
}