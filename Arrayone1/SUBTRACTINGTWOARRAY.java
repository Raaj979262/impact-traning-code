package Arrayone1;
import java.util.*;

class Solution {
    static int[] calDiff(int[] a, int[] b, int n, int m) {
        int maxi = Math.max(n, m);
        int[] ans = new int[maxi];
        
        // Pad smaller array with leading zeros
        int[] arr1 = new int[maxi];
        int[] arr2 = new int[maxi];
        System.arraycopy(a, 0, arr1, maxi - n, n);
        System.arraycopy(b, 0, arr2, maxi - m, m);

        int borrow = 0;
        for (int i = maxi - 1; i >= 0; i--) {
            int diff = arr1[i] - arr2[i] - borrow;
            if (diff < 0) {
                diff += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }
            ans[i] = diff;
        }

        // Remove leading zeros
        int start = 0;
        while (start < ans.length - 1 && ans[start] == 0) {
            start++;
        }
        return Arrays.copyOfRange(ans, start, ans.length);
    }

    public static void main(String[] args) {
        int[] arr1 = {1,0,0,0};
        int[] arr2 = {9,9};
        int[] res = calDiff(arr1, arr2, arr1.length, arr2.length);
        for (int x : res) System.out.print(x + " "); // Output: 9 0 1
    }
}

