import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Palindrome_Partitioning {
    public boolean isPalin(String s, int i, int j) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }

        return true;
    }

    public List<List<String>> partition(String s, int i, List<List<String>>[] dp) {
        if (dp[i] != null) return dp[i];
        List<List<String>> ans = new ArrayList<>();
        if (i >= s.length()) return ans;
        for (int k = i; k < s.length(); k++) {
            if (isPalin(s, i, k)) {
                String substr = s.substring(i, k + 1);
                List<List<String>> temp = new ArrayList<>(partition(s, k + 1, dp));
                if (temp.isEmpty()) {
                    ans.add(new ArrayList<>(List.of(substr)));
                    continue;
                }
                for (List<String> subList : temp) {
                    List<String> newList = new ArrayList<>(List.of(substr));
                    newList.addAll(subList);
                    ans.add(newList);
                }
            }
        }
        dp[i] = new ArrayList<>(ans);
        return ans;

    }

    public List<List<String>> partition(String s) {
        List<List<String>>[] dp = new List[s.length() + 1];
        return partition(s, 0, dp);

    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string ");
        String s = sc.nextLine();
        System.out.println(new Palindrome_Partitioning().partition(s));
    }
}
