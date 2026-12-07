
/**
 * Represents a full-time employee annual salary.
 * Inherits from Employee and formats salary output as currency
 *
 * @author Angie Messer angiemesser@ymail.com
 * @version v.1
 * @since 12/6/2026
 */
public class FullTime extends Employee
{
    // annual salary forfull-time employee
    private double salary;

    /**
     * no arg Constructor for objects of class FullTime
     * Constructs a defulat Fulltime employee with no name,
     * hire year 0, ID "onboarding", and salary 0.0.
     */
    public FullTime()
    {
        super ();
        salary = 0.0; 
    }

    /**
     * parameterized Constructor for objects of class Fulltime
     * Constructs a FullTime employee with the specified details and salary
     * 
     * @param name the employee's name
     * @param hireYear the year the employee was hired
     * @param idNum the employee's ID number
     * @param salary the employee's annual salary
     */
    public FullTime(String name, int hireYear, String idNum, double salary)
    {
        super(name,hireYear,idNum);
        this.salary = salary;
    }

    /**
     * Returns a formatted string with employee details and salary
     * formattd with a dollar sign, commas, and two decimal places
     * 
     * @return formatted string representation of the FullTime employee
     */
    @Override
    public String toString(){
        String output = super.toString() + String.format("\nSalary: $%,.2f",salary);
        return output; 
    }

    /**
     * Updates the employee's salary.
     * 
     * set salary to input
     * @param salary set salary to input passed in
     */
    public void setSalary(double salary){
        this.salary = salary; 
    }
}