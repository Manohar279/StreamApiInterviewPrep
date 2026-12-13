
//remove duplicates and sort them in descending order

package practiceProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class Demo {
    public static void main(String[] args){
        List<Integer> list=new ArrayList<>(Arrays.asList(5,6,3,1,2,9,2,4,3));

        List<Integer> result = list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(result);
    }
}
