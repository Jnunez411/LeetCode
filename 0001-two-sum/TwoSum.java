
public class TwoSum {
    public record Pair(int first , int second){}
    public static void main (String[] args){
        //create array 
        int [] nums = {2, 7, 11, 15};
        int target = 13;
        Pair twoSum = twoSum(nums, target);
        System.out.print(twoSum);
        // iterate through array and check if the sum of two numbers equals the target
        System.out.println("Hello World");
    }
    public static Pair  twoSum(int[] nums,int target){
        //iterate through the whole array
        for (int i =0 ; i <nums.length ; i++){
            for (int j =i+1  ; j <nums.length; j++){
                if (nums[i] + nums[j] == target){
                    return new Pair(i, j);
                }
            }
        }
        return null;
    }
    
}
