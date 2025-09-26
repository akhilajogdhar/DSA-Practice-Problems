import java.util.*;
import java.util.stream.Collectors;

public class Subsets {

    public static List<List<Integer>> createSubsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        solution(ans, curr, nums, 0);
        return ans;
    }

    public static void solution(List<List<Integer>> ans, List<Integer> curr, int[] input, int index) {
        ans.add(new ArrayList<>(curr));
        for(int i =index; i<input.length ;i++){
            curr.add(input[i]);
            solution(ans, curr, input, i+1);
            curr.remove(curr.size() -1);
        }
    }


    public static void main(String[] args) {
        int[] input = {1, 2, 3};
        List<List<Integer>> out = createSubsets(input);
        System.out.println(out);
//        List<Integer> list = out.stream().flatMap(Collection::stream).collect(Collectors.toList());
//
//        System.out.println(list);

    }
}



