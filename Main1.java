public class Main1 {
    public static int largestElement(int[] nums) {
        if (nums.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        
        int largest = nums[0]; // Initialize with first element
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > largest) {
                largest = nums[i];
            }
        }
        return largest;
    }
    
    public static void main(String args[]){
        int [] nums = {1,6,37,99,-9};
        System.out.println(largestElement(nums));
    }
}