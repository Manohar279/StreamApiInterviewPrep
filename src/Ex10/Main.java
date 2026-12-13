package Ex10;

import Ex10.Employee;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Ex10.Employee> employees = new ArrayList<>(Arrays.asList(
                new Ex10.Employee("Abhishek", "IT", 50000),
                new Ex10.Employee("Ankit", "IT", 70000),
                new Ex10.Employee("Rahul", "HR", 40000),
                new Ex10.Employee("Tina", "HR", 45000),
                new Ex10.Employee("Esha", "Finance", 60000),
                new Ex10.Employee("Naman", "Finance", 55000),
                new Ex10.Employee("Sachit", "IT", 80000),
                new Ex10.Employee("Pushp", "Marketing", 50000),
                new Employee("Sumit", "Marketing", 52000)
        ));

        Integer result = employees.parallelStream()
                .map(emp -> emp.getSalary())
                .reduce(0, (a, b) -> a + b);

        System.out.println(result);


    }

}
