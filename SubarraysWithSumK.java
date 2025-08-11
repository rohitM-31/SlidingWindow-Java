import java.util.*;

public class SubarraysWithSumK {
    public static List<List<Integer>> findSubArr(int[] arr, int k) {
        List<List<Integer>> result = new ArrayList<>();
        int n = arr.length;

        for (int start = 0; start < n; start++) {
            int sum = 0;
            List<Integer> temp = new ArrayList<>();
            for (int end = start; end < n; end++) {
                sum += arr[end];
                temp.add(arr[end]);

                if (sum == k) {
                    result.add(new ArrayList<>(temp)); // store copy
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 1, 2, 4, 3};
        int k = 7;
        
        List<List<Integer>> res = findSubArr(arr, k);
        
        if (res.isEmpty()) {
            System.out.println("No subarrays found with sum = " + k);
        } else {
            for (List<Integer> sub : res) {
                System.out.println(sub);
            }
        }
    }
}
