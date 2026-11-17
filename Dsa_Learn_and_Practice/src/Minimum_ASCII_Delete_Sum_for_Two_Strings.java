import java.util.Scanner;

public class Minimum_ASCII_Delete_Sum_for_Two_Strings {
    public int count(String s, int index) {
        int count = 0;
        for (; index < s.length(); index++) count += s.charAt(index);
        return count;
    }

    public int min(String s1, String s2, int i, int j, int[][] dp) {
        if (i >= s1.length() && j < s2.length()) {
            dp[i][j] = count(s2, j);
            return dp[i][j];
        } else if (i < s1.length() && j >= s2.length()) {
            dp[i][j] = count(s1, i);
            return dp[i][j];
        } else if (i >= s1.length()) return 0;

        // System.out.println(i+" "+j);
        if (dp[i][j] != 0) return dp[i][j];
        if (s1.charAt(i) != s2.charAt(j)) {
            dp[i][j] = Math.min(s1.charAt(i) + min(s1, s2, i + 1, j, dp), s2.charAt(j) + min(s1, s2, i, j + 1, dp));
        } else {
            dp[i][j] = min(s1, s2, i + 1, j + 1, dp);
        }
        return dp[i][j];
    }

    public int minimumDeleteSum(String s1, String s2) {
        int[][] dp = new int[s1.length() + 1][s2.length() + 1];
        return min(s1, s2, 0, 0, dp);

    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first string ");
        String s1 = sc.next();
        System.out.println("enter the second string ");
        String s2 = sc.next();
        System.out.println(new Minimum_ASCII_Delete_Sum_for_Two_Strings().minimumDeleteSum(s1, s2));
    }
}
