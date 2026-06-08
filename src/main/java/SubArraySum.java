import java.util.List;

public class SubArraySum {

    public boolean algo(List<Integer> nums, int target) {
        if (nums == null) return false;

        for (int i = 0; i < nums.size(); ++i) {
            int tmp = 0;
            for (int j = i; j < nums.size(); ++j) {
                tmp += nums.get(j);
                if (tmp == target) {
                    return true;
                }
            }
        }
        return false;
    }
}