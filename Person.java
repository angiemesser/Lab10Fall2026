
/**
 * Represents a person with a name and a shared current year constant.
 * Acts as the base class for employees in the HR system.
 *
 * @author Angie Messer, angiemesser@ymail.com
 * @version v1.0
 * @since 12/6/2026
 */
public class Person
{
    //Constant for value of current year
    public static final int CURRENT_YEAR = 2026;

    //instance variable
    private String name;

    /**
     * Constructor for objects of class Person
     * Constructs a Person with the default name "No name yet"
     */

    public Person()
    {
        name = "No name yet";
    }

    /**
     * Constructor for objects of class Person
     * Constructs a Person with the specified name.
     * 
     * @param name the person's name
     */
    public Person(String name)
    {
        this.name = name;
    }

    /**
     * Setter for name 
     * Updates the person's name
     * 
     * @param name set name of person
     */
    public void setName(String name){
        this.name = name;
    }

    /**
     * Getter for name
     * Returns the person's name
     * 
     * @return the person's name
     */
    public String getName(){
        return name; 
    }

    /**
     * Person toString
     * Returns a formatted string containing the person's name.
     * 
     * @return formatted string in the form "Name:name"
     */
    @Override
    public String toString(){
        String output = "Name: " + name;
        return output;
    }
}