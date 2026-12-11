
import java.util.HashSet;

public class ArrayElementsAddUsingHashSet {
    public static void main(String[] args) {

 int[] arr = {2, 4, 6, 8, 10};
HashSet<Integer> set = new HashSet<>();
int sum = 0;
for (int num : arr) {
            set.add(num);
        }

for (int num : set) {
sum = sum + num;
System.out.print(sum + " ");
  }
 }
}