
package firstProject1;

import java.util.Arrays;

public class basics {
	public static void main(String[] args) {
		int[] arr = {40, 50, 60, 70, 80};
		int n = arr.length;
		long[] suffix = new long[n];
		suffix[n-1] = arr[n-1];
		
		for(int i =n-2; i>=0; i--) {
			suffix[i] = suffix[i+1] + arr[i];
		}
	
		System.out.println(Arrays.toString(suffix));
	}
}
	
	