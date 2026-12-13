//Given a list of Employees, print all employee names. Their order doesn't matter, but the operation should be very fast.

package Ex9;

import Ex9.Employee;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Ex9.Employee> employees = new ArrayList<>(Arrays.asList(
                new Ex9.Employee("Abhishek", "IT", 50000),
                new Ex9.Employee("Ankit", "IT", 70000),
                new Ex9.Employee("Rahul", "HR", 40000),
                new Ex9.Employee("Tina", "HR", 45000),
                new Ex9.Employee("Esha", "Finance", 60000),
                new Ex9.Employee("Naman", "Finance", 55000),
                new Ex9.Employee("Sachit", "IT", 80000),
                new Ex9.Employee("Pushp", "Marketing", 50000),
                new Employee("Sumit", "Marketing", 52000)
        ));
        employees.parallelStream()
                .map(emp->emp.getName())
                .forEach(name->System.out.println(name));
    }
}
