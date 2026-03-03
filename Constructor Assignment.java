//**************************************
// * Program Explanation
// * 
// * This program uses the Student class to create
// * overloaded constructors with different parameters.
// * The constructors are then used to create new Student
// * objects. Each Student object will use the best matched
// * constructor, based on the data types used in the arguments.
// * 
// * 
// * 
// **************************************/

//Using package "exercise3" to provide us the class we want to use
package exercise3;

//Using the class named "Student". This class is public, which means that
//it can be seen by our other "TestStudent" class.
public class Student 
{
    /*Created 3 class data fields that hold the student's school year,
    the student's major, and their GPA. The school year is an int because
    it will be a small whole number. The major is a String since it will be
    a string of characters, and GPA is a double because GPA is typcally
    shown with a decimal point. All classdata  fields are private so that the
    class data fields cannot be changed by other class's methods.
    */
   private int schoolYear;
   private String major;
   private double gpa; 
    
   /*The first constructor is created to hold 3 parameters, each assigned to
   the data fields schoolYear, major, and gpa. All constructors use the same
   name as their class. If a new Student object is created with 3 arguments
  using the same data types in the same order, or implicitly casted, it 
  will be matched with this constructor.
    */
   
 public Student(int yearInSchool, String studentMajor, double studentGPA)
   {
      schoolYear = yearInSchool;
      major = studentMajor;
      gpa = studentGPA;
   }
   
 /*The second constructor created makes it an overloaded constructor because
 I now have 2 constructors with the same name, "Student". This constructor, 
 however, has only 1 parameter. This means that when a new Student object
 is created, if it only has one int argument, then it will be matched with
 this constructor. The major and gpa already have assigned values within this
 constructor.
 */
   public Student(int yearInSchool)
   {
      schoolYear = yearInSchool;
      major = "UND";
      gpa = 0.0;
   }
   
   /*The third  overloaded constructor created uses only 2 parameters. Just 
   using an int data type and then a String. That means if a new Student object
   is created using an int for its first argument and a String for its second, 
   then it will be matched with this constructor. This constructors parameters
   cannot be implicitly casted if using a double data type.
 */
    public Student(int yearInSchool,String studentMajor)
   {
      schoolYear = yearInSchool;
      major = studentMajor;
      gpa = 0.0;
   }
    
    /*This method will be used to display the students school year, major
    and GPA when it is called in the main method.
 */
    public void display()
   {
        System.out.println("The student's school year is " + schoolYear + 
                ". Their major is " + major + ", and GPA is " + gpa + ".");
   }
}
