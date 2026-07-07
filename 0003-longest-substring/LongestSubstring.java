import java.util.HashSet;
import java.util.Set;

class Solution {
    // this uses a sliding window 
    // sliding windows are used used to solve problems that involve subarray or substring or window.
    public int lengthOfLongestSubstring(String s) {
        
        int leftPtr =0 ;
        int size = s.length();
        int max =0 ; // max size
        Set<Character> slidingWindow = new HashSet<>();
        for (int rightPtr =0 ; rightPtr < size ; rightPtr++){
            char c = s.charAt(rightPtr);
            
            //as long as the char is in the set move the leftptr and remove elements 
            while (slidingWindow.contains(c)){
                slidingWindow.remove(s.charAt(leftPtr));
                leftPtr++; 
            }
            slidingWindow.add(c);
            max = Math.max(max, rightPtr - leftPtr + 1);
        }
        return max;
    }
}