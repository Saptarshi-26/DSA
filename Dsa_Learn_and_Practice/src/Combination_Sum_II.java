import java.util.*;

public class Combination_Sum_II {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        HashMap<List<Integer>, Integer> map = new HashMap<>();
        for (int i = candidates.length - 1; i >= 0; i--) {
            HashMap<List<Integer>, Integer> temp = new HashMap<>();
            for (Map.Entry<List<Integer>, Integer> entry : map.entrySet()) {
                int val = entry.getValue();
                if (val + candidates[i] <= target) {
                    PriorityQueue<Integer> key = new PriorityQueue<>(entry.getKey());
                    key.add(candidates[i]);
                    List<Integer> keyList = new ArrayList<>();
                    while (!key.isEmpty()) {
                        keyList.add(key.poll());
                    }
                    temp.put(new ArrayList<>(keyList), val + candidates[i]);
                }
            }
            map.put(new ArrayList<>(List.of(candidates[i])), candidates[i]);
            map.putAll(temp);
        }
        List<List<Integer>> ans = new ArrayList<>();
        for (Map.Entry<List<Integer>, Integer> entry : map.entrySet()) {
            if (entry.getValue() == target) {
                ans.add(entry.getKey());
            }
        }
        return ans;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no of candidates ");
        int[] candidates = new int[sc.nextInt()];
        System.out.println("enter the candidates ");
        for (int i = 0; i < candidates.length; i++) {
            candidates[i] = sc.nextInt();
        }
        System.out.println("enter the target ");
        int target = sc.nextInt();
        System.out.println(new Combination_Sum_II().combinationSum2(candidates, target));
    }
}
