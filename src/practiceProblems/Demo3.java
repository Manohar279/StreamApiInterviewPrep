//find second highest number in a list

package practiceProblems;

import java.util.*;

public class Demo3 {
    public static void main(String[] args){
        List<Integer> list=new ArrayList<>(Arrays.asList(4,50,87,63,3,98));

        Optional<Integer> result = list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        if(result.isPresent()){
            System.out.println(result.get());
        }
    }

}
