// Time Complexity: O(n) — two linear passes over strings of equal length n with O(1) average HashMap operations
// Space Complexity: O(1) — at most 26 lowercase English letters stored in the map (O(k) for k distinct Unicode chars)
package dsa.arrays;
import java.util.HashMap;
import java.util.Map;
public class LC242_ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        Map<Character,Integer> m = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            m.put(ch,m.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            if(!m.containsKey(ch)||m.get(ch)==0){
                return false;
            }
            m.put(ch,m.get(ch)-1);
        }
        return true;
    }
}