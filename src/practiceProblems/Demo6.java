//find frequency of elements in a list

package practiceProblems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo6 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(5, 4, 3, 9, 8, 1, 2, 4, 6, 7, 4, 3, 2, 6, 9, 7);

        Map<Integer, Long> result2 = list.stream()
                .collect(Collectors.groupingBy(elem -> elem, Collectors.counting()));

        System.out.println(result2);



    }
}
