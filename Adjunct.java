
/**
 * Represents an adjunct employee paid by hours worked and hourly rate
 * Inherits from Employee and calculates total salary as hours times hourly rate..
 *
 * @author Angie Messer angiemesser@ymail.com
 * @version v.1
 * @since 12/6/2026 
 */
public class Adjunct extends Employee
{
    // instance variables
    private double hours;
    private double hrRate;

    /**
     * no arg Constructor for objects of class Adjunct
     * Constructs a default Adjunct employee with no name,
     * hire year 0, ID "Onboarding", 0.0 hours, and 0.0 hourly rate
     */
    public Adjunct()
    {
        super ();
        hours = 0.0;
        hrRate = 0.0; 
    }

    /**
     * paramaterized Constructor for objects of class Adjunct
     * constructs an adjunct employee with the specified details, hours
     * and hourly rate.
     * 
     * @param name the employee's name
     * @param hireYear the year the employee was hired
     * @param idNum the employee's ID number
     * @param hours the number of hours worked
     * @param hrRate the hourly pay rate
     */
    
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate)
    {
        super (name,hireYear,idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /**
     * computes salary based on hours * hourly rate
     * 
     * @return hours * hourly rate
     */
    public double getSalary(){
        return hours*hrRate;
    }

    /**
     * Returns a formatted string with employee details,hours,
     * formatted hourly rate, and formatted salary.
     * 
     * @return formatted string representation of the Adjunct employee
     */
    @Override
    public String toString(){
        String output = super.toString() + "\nHours: " + String.format(" , Hourly Rate: %.2f",hrRate) +
            String.format(", Salary: $%,.2f",getSalary());
        return output;
    }
}