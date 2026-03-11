import java.util.ArrayList;
import java.util.Collections;

public class largestnumberinanarray {

	 public static void main(String[] args) {

	        int arr[] = {10, 50, 2, 100, 109};

	        ArrayList<Integer> list = new ArrayList<>();

	        for (int num : arr) {
	            list.add(num);
	        }

	        Collections.sort(list);

	        int largest = list.get(list.size() - 1);
	        int secondLargest = list.get(list.size() - 2);

	        System.out.println("The largest element is " + largest);
	        System.out.println("The second largest element is " + secondLargest);
	    }



}
