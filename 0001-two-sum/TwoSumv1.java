import java.util.HashMap;
import java.util.Map;

public class TwoSumv1 {
    public record Pair (int first, int second ){
    }
    public static void main (String[] args){
        int[] nums = {2, 7, 11, 15};
        int target = 13;
        Pair result = twoSumv1(nums, target);
        System.out.println("Indices: " + result.first() + ", " + result.second());
    }
    public static Pair twoSumv1(int[] nums, int target ){
         Map<Integer, Integer> map = new HashMap<>();
        for (int i =0 ; i<nums.length ; i++ ){
            // target = nums[i]+nums[x]
            // complment -> target - nums[i]
            int complement = target-nums[i];
            if (map.containsKey(complement)){
                return new Pair(i, map.get(complement));
            }
            map.put(nums[i], i);
        }
        return new Pair(-1, -1); // no solution found
    }
}
