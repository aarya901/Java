 /**
 * Totor class is a child class that inherits properties from Teacher class
 * @author Aarya Gautam
 * @version Janauary 25, 2024
 */
public class Tutor extends Teacher
{
    //declaring instance variables
    private double salary;
    private String specialization; 
    private String academic_qualifications;
    private int performanceIndex;
    private boolean isCertified;
    
    //constructor
    public Tutor(int teacherID,String teacherName,String address,String workingType,String employment_Status,double salary,String specialization,String academic_qualifications,int performanceIndex,int working_hours)
    {
        //calling the constructor in parent class using super
        super(teacherID,teacherName,address,workingType,employment_Status);
        //calling setter method of working hours
        setWorking_hours(working_hours);
        this.salary= salary;
        this.specialization=specialization;
        this.academic_qualifications=academic_qualifications;
        this.performanceIndex=performanceIndex;
        this.isCertified= false;
    }
    
    //corresponding accessor method for attribute respective attributes
    //returning instance variable salary
    public double getSalary()
    {
          return this.salary;
    }

    //returning instance variable specialization
    public String getSpecialization()
    {
        return this.specialization;
    }

    //returning instance variable academic_qualifications
    public String getAcademicQualifications()
    {
        return this.academic_qualifications;
    }
    
    //returning instance variable performanceIndex
    public int getPerformanceIndex()
    {
        return this.performanceIndex;
    }
    
    //returning instance variable isCertified
    public boolean getIsCertified()
    {
        return this.isCertified;
    }
    
    //mutator method
    public void setSalary(double salary,int performanceIndex)
    {
        this.performanceIndex=performanceIndex;
        //calculating the new salary along with the appraisal percent
        
        if(performanceIndex> 5 && getWorking_hours()> 20) {
            if(performanceIndex>= 5 && performanceIndex<= 7) {
                salary= this.salary + 0.05* this.salary;
            }
            
            else if(performanceIndex== 8 || performanceIndex== 9) {
                salary= this.salary + 0.1* this.salary;
            }
            
            else if(performanceIndex==10) {
                salary= this.salary + 0.2* this.salary;
            }
            else {
                salary=this.salary;
            }
            
            isCertified= true;
        }
        else {
            System.out.println("No appraisal in salary");
        }
        //to ensure that the value you change in setSalary method will also change value of the instance variable
        this.salary=salary; 
        
        System.out.println("New salary is "+ salary);
        
    }
    
    //method created to remove tutor
    public void removeTutor()
    {
        //this will remove tutor if the tutor is not cetified
        if (!isCertified) {
            salary = 0;
            specialization = "";
            academic_qualifications = "";
            performanceIndex = 0;
            isCertified = false;
            System.out.println("Tutor is removed");
        }
        else {
            System.out.println("Tutor cannot be removed");
        }
        
    }
    
    //display method created to display value stored in attributes
    @Override
    public void display()
    {
        //will only print these if tutor is certified
        if (isCertified) {
            super.display();
            System.out.println("Salary: "+ salary);
            System.out.println("Specialization: "+ specialization);
            System.out.println("Academic Qualifications: "+ academic_qualifications);
            System.out.println("Performance Index: "+ performanceIndex);
        }
        else {
            super.display();
        }
    }
}