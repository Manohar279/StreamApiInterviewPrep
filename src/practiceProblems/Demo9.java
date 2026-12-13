package practiceProblems;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class Demo9 {
    public static void main(String[] args){
        List<Integer> list=new ArrayList<>();

        IntStream.range(1,100)
                .parallel()
                .forEach(elem->list.add(elem));
    }
}
