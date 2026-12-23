import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;

public class Divide_Intervals_Into_Minimum_Number_of_Groups {
    public int findNextGreater(List<int[]> sortByFirst, int target) {
        if (sortByFirst.isEmpty()) return -1;
        int i = 0;
        int j = sortByFirst.size() - 1;
        int mid = (i + j) / 2;
        while (i <= j) {
            if (sortByFirst.get(mid)[0] <= target) {
                i = mid + 1;
            } else {
                j = mid - 1;
            }
            mid = (i + j) / 2;

        }
        if (sortByFirst.get(mid)[0] <= target) {
            if (mid + 1 < sortByFirst.size() && sortByFirst.get(mid + 1)[0] > target) {
                return mid + 1;
            }
            return -1;
        }
        if (sortByFirst.get(mid)[0] > target) {
            return mid;
        }
        return -1;
    }

    public int minGroups(int[][] intervals) {

        List<int[]> sortByFirst = new ArrayList<>(Arrays.asList(intervals));
        sortByFirst.sort((a, b) -> (a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]));
        int countGrp = 0;
        while (!sortByFirst.isEmpty()) {
            int target = sortByFirst.getFirst()[1];
            sortByFirst.removeFirst();
            int index = findNextGreater(sortByFirst, target);
            while (!sortByFirst.isEmpty() && index != -1) {
                int nextInterval = sortByFirst.get(index)[1];
                sortByFirst.remove(index);
                index = findNextGreater(sortByFirst, nextInterval);
            }
            countGrp++;
        }

        return countGrp;
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the no if intervals ");
        int[][] intervals = new int[sc.nextInt()][2];
        System.out.println("enter tbe intervals ");
        IntStream.range(0, intervals.length).forEach(index -> {
            intervals[index][0] = sc.nextInt();
            intervals[index][1] = sc.nextInt();
        });
        System.out.println(new Divide_Intervals_Into_Minimum_Number_of_Groups().minGroups(intervals));

    }
}
