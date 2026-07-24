

// public class LongestSubarray {



// public static int longestSubarray(int[] arr, int k) {
//     int left = 0;
//     int sum = 0;
//     int maxLength = 0;

//     for (int right = 0; right < arr.length; right++) {
//         sum += arr[right];

//         while (sum > k) {
//             sum -= arr[left];
//             left++;
//         }

//         maxLength = Math.max(maxLength, right - left + 1);
//     }

//     return maxLength;
// }
// }




// count of subarrays with sum = k. arr[1,0,1,1,2,0,1,0,0]  k=2


import java.util.*;
public class Main {
    public static int countSubarrays(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int count = 0;
        map.put(0, 1);
        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 1, 2, 0, 1, 0, 0};
        int k = 2;
        System.out.println("Count = " + countSubarrays(arr, k));
    }
}