public class Employee {
    private String name;
    private int hoursWorked;
    private double hourlyRate;

    public Employee(String name, int hoursWorked, double hourlyRate) {
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public String getName() {
        return name;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double calculateSalary(){
        if (hoursWorked > 40){
            int extraHours = hoursWorked - 40;
            return (40 * hourlyRate) + extraHours * (hourlyRate * 1.5);
        }
        return hourlyRate * hoursWorked;
    }
}
