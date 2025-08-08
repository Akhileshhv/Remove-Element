package Leetcode;

	import java.util.Scanner;

	public class removeElement {

	    public static int removeElement(int[] nums, int val) {
	        int k = 0;

	        for (int i = 0; i < nums.length; i++) {
	            if (nums[i] != val) {
	                nums[k] = nums[i];
	                k++;
	            }
	        }

	        return k;
	    }

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Step 1: Get array size
	        System.out.print("Enter the number of elements: ");
	        int n = scanner.nextInt();

	        // Step 2: Get array elements
	        int[] nums = new int[n];
	        System.out.println("Enter the elements of the array:");
	        for (int i = 0; i < n; i++) {
	            nums[i] = scanner.nextInt();
	        }

	        // Step 3: Get the value to remove
	        System.out.print("Enter the value to remove: ");
	        int val = scanner.nextInt();

	        // Step 4: Call the method
	        int k = removeElement(nums, val);

	        // Step 5: Print results
	        System.out.println("Number of elements after removing " + val + ": " + k);
	        System.out.print("Modified array (first " + k + " elements): ");
	        for (int i = 0; i < k; i++) {
	            System.out.print(nums[i] + " ");
	        }

	        scanner.close();
	    }
	


}
