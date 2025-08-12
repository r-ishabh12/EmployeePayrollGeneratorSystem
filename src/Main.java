import java.sql.SQLOutput;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

       for (int i = 0; i < 3; i++){
           System.out.println("Name : ");
           String name = sc.nextLine();
           System.out.println("Hours Worked : ");
           int hoursWorked = sc.nextInt();
           System.out.println("Hourly Rate: ");
           double hourlyRate = sc.nextDouble();
           sc.nextLine();
           if (hourlyRate < 0 || hoursWorked < 0){
               System.out.println("invalid input. Try again");
               i--;
               continue;
           }
           employees.add(new Employee(name,hoursWorked,hourlyRate));
       }

       for (Employee emp : employees){
           System.out.printf("%s: %.2f%n", emp.getName(), emp.calculateSalary());
       }

        Employee highestPaid = Collections.max(employees, Comparator.comparing(Employee::calculateSalary));
        System.out.printf("Highest Paid: %s: %.2f%n", highestPaid.getName(), highestPaid.calculateSalary());

    }
}