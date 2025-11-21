/**
 * Teacher class is a parent class in this coursework which lets the child class(Lecturer and Tutor) access its properties
 * @author Aarya Gautam
 * @version Janauary 25, 2024
 */
public class Teacher
{
    //declaring instance variables
    private int teacherID;     
    private String teacherName;  //encapsulation and data hiding
    private String address;
    private String workingType;
    private String employment_Status;
    private int working_hours;
    
    //constructor
    public Teacher(int teacherID,String teacherName,String address,String workingType,String employment_Status)
    {
         //variable values are stored in instance variable
         this.teacherName= teacherName;
         this.teacherID= teacherID;
         this.address= address;
         this.workingType= workingType;
         this.employment_Status= employment_Status;
        
    }
    
    //creating accessor methods
    //returning instance variable teacehrID
    public int getTeacherID()
    {
        return this.teacherID;
    }
    
    //returning instance variable teacehrName
    public String getTeacherName()
    {
        return this.teacherName;
    }
    
    //returning instance variable address
    public String getAddress()
    {
        return this.address;
    }
    
    //returning instance variable workingType
    public String getWorkingType()
    {
        return this.workingType;
    }
    
    //returning instance variable emplyment_Status
    public String getEmployment_Status()
    {
        return this.employment_Status;
    }
    
    //returning instance variable working_hours
    public int getWorking_hours()
    {
        return this.working_hours;
    }
    
    //creating setter method for working hours
    public void setWorking_hours(int working_hours)
    {
         //initializing value for working_hours
         this.working_hours= working_hours; 
    }
    
    //creating display method to print the information stored in the attributes.
    public void display()
    {
        
        System.out.println("Teacher ID: "+ teacherID);
        System.out.println("Name: "+ teacherName);
        System.out.println("Address: "+ address);
        System.out.println("Working Type: "+ workingType);
        System.out.println("Employment Status: "+ employment_Status);
        
        //value in working_hours will only be printed if it is more than 1
        if(working_hours>0) {
            System.out.println("Working hours :"+ working_hours);
        }
        else {
            System.out.println("Working hours is not assigned");
        }
        
    }
}
