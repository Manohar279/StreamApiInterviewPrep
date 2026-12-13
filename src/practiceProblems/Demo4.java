//Divide the numbers into even and odd

package practiceProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo4 {
    public static void main(String[] args){
        List<Integer> list=new ArrayList<>(Arrays.asList(1,2,3,4,5,6));

        Map<Boolean, List<Integer>> result = list.stream()
                .collect(Collectors.partitioningBy(elem -> elem % 2 == 0));

        System.out.println(result);


    }
}
