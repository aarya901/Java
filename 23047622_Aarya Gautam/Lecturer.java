/**
 * Lecturer class is a child class that inherits properties from Teacher class
 * @author Aarya Gautam
 * @version Janauary 25, 2024
 */
public class Lecturer extends Teacher
{
    //creating instance variables
   private String department;
   private int yearsOfExperience;
   private int gradedScore;
   private boolean hasGraded;
   
   //constructor
   public Lecturer(int teacherID,String teacherName,String address,String workingType,String employment_Status,String department,int yearsOfExperience,int working_hours)
   {
       //calling the constructor in parent class using super
       super(teacherID,teacherName,address,workingType,employment_Status);
       //calling setter method of working hours
       setWorking_hours(working_hours);
       this.department=department;
       this.yearsOfExperience=yearsOfExperience;
       this.gradedScore=0;
       this.hasGraded=false;
   }
   
   //corresponding accessor method for attribute respective attributes
   //returning instance variable department
   public String getDepartment()
   {
       return this.department;
   }
   
   //returning instance variable yearsOfExperience
   public int getYearsOfExperience()
   {
        return this.yearsOfExperience;
   }
   
   //returning instance variable gradedScore
   public int getGradedScore()
   { 
       return this.gradedScore;
   }
   
   //returning instance variable employment_Status
   public boolean getHasGraded()
   {
        return this.hasGraded;
   }
   
   //setting value of gradedScore and assigning it to instance variable
   public void setGradedScore(int gradedScore)
   {
       this.gradedScore=gradedScore;
   }
   
   //creating a method to calculate the grade
   public void gradeAssignment(int yearsOfExperience,String department,int gradedScore)
   {
       String grade;
       
       //checking if department is relevant,ie value of department in instance method and gradeAssignment() method should be same
       if(department.equals(this.department) && yearsOfExperience>=5)
       {
           if(this.gradedScore>=70 && this.gradedScore<=100) {
               grade="A";
           }
           else if(this.gradedScore>=60 && this.gradedScore<70) {
               grade="B";
           }
           else if(this.gradedScore>=50 && this.gradedScore<60) {
               grade="C";
           }
           else if(this.gradedScore>=40 && this.gradedScore<50) {
               grade="D";
           }
           else if(this.gradedScore<40) {
               grade="E";
           }
           else {
               grade="Fail";
           }
           hasGraded=true;
       }
       else {
           grade="Not eligible";
       }
       //hasGraded will be set to true after it satisfies the condition
       System.out.println("Grade is: "+grade);
   }
   
   //creating a display method to print the value stored in attributes
   @Override
   public void display()
   {
       super.display();
       System.out.println("Department: " + department);
       System.out.println("Years of Experience: " + yearsOfExperience);
        
       //gradedScore  will only be displayed if it has been graded
        if (hasGraded) {
            System.out.println("Graded Score: " + gradedScore);
        }
        else {
            System.out.println("Graded Score: Has not been graded");
        }
       
   }

}
