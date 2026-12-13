//You have a list of lists.Convert it into single list with all elements.Remove duplicates if any.


package practiceProblems;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo8 {
    public static void main(String[] args){
        List<List<Integer>> listofLists= Arrays.asList(
                Arrays.asList(1,2,3,4),
                Arrays.asList(3,4,5,6),
                Arrays.asList(7,8,1,2),
                Arrays.asList(9,10,5,6),
                Arrays.asList(11,12,7,8)
        );

        List<Integer> result = listofLists.stream()
                .flatMap(innerList -> innerList.stream())
                .distinct()
                .collect(Collectors.toList());

        System.out.println(result);


    }


}
