package firstProject1;

public class SlidingWindow {
	
	    public static void main(String[] args) {
	        int[] arr = {1, 2, 3, 4, 5};
	        int k = 2;
	        int target = 7;

	        for (int i = 0; i <= arr.length - k; i++) {
	            int sum = 0;

	            for (int j = i; j < i + k; j++) {
	                sum += arr[j];
	            }

	            if (sum == target) {
	                for (int j = i; j < i + k; j++) {
	                    System.out.print(arr[j] + " ");
	                }
	                System.out.println();
	            }
	        }
	    }
	}
	

		



