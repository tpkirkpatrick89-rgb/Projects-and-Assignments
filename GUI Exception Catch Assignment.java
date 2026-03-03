/**************************************
* Program Explanation
* 
* This is a GUI application that will prompt the user for
* 2 numbers to divide, giving an integer result. The program is
* designed to give errors if the user enters a zero to be divided, 
* or enters in any other data type aside from numeric.
* 
**************************************/

package exercise7;

//We must import the javax.swing.JOptionPane package to gain access to the 
//JOptionPane class.JOptionPane allows for the dialog.
import javax.swing.JOptionPane;
public class Exercise7
{

    public static void main(String[] args) 
    {
// Initialized int variables for the users numerator, denominator and the result
//since all will be numeric. The result will be an integer
       int numerator = 0;
       int denominator = 0;
       int result = 0;
       
//A string variable is declared, which will hold the String input from the
//user
       String stringInput; 
       
//We use keyword try to execute the block of code because we are acknowledging
//that an exception is likely to occur
       try
        {
/*stringInput is initialized to the showInputDialog() method, which is called
by first referencing the JOptionPane class, a dot, and then the method name.
The first argument in the showInputDialog() method is null, which just ensures
that the dialog box is displayed at the center of the screen. The 2nd argument 
is the message that prompts the user to enter in a numerator as part of our
division operation. The 3rd arguement is the title which will be displayed in
the title bar, and the 4th argument is a class field which describes the type
of dialog box we are using, which is just a message that prompts the user for
information, thus INFORMATION_MESSAGE is our 4th argument.
 */
        stringInput = JOptionPane.showInputDialog(null,
        "Enter a number for the numerator","Numerator",
        JOptionPane.INFORMATION_MESSAGE);
        
/*Since the showInputDialog()method returns a String as the user response, we
must convert the string to integer using the parseInt() method from the 
Integer wrapper class, automatically imported from the java.lang package.
Similarly, we are calling the method by referencing its originating class,
the Integer class, a dot, and then the name of the method itself. 
We are passing the stringInput, which was initialized as our users response 
when using the JOptionPane dialog box. We initialize it to the numerator
variable.
*/
        numerator = Integer.parseInt(stringInput);

//Same process for user input for the denominator as explained for the
//numerator. The user is prompted to enter a denominator for our division 
//operation. Another difference is that the title bar will display 
//"denominator".
        stringInput = JOptionPane.showInputDialog(null,
        "Enter a number for the denominator","Denominator",
        JOptionPane.INFORMATION_MESSAGE);
//showInputDialog returns a String response, so it must be converted to int.
//The users 2nd input is stored in the variable denominator.
        denominator = Integer.parseInt(stringInput);

//Our variable result is initialized to store the division operation.        
        result = numerator / denominator;
        }
       
/*After our try block, keyword catch is used to create a catch block that will
handle thrown exceptions. Each catch block will catch one type of exception.
After keyword catch,the exception type and idenifier must be in parantheses.
Our exception type is from the built-in class, ArithmeticException. And the
identifier for the ArithmeticException object is named mistake.       
*/       
       catch(ArithmeticException mistake)
        {
/*In the catch block is what action we will take to handle the error condition.
The action taken is to use the showMessageDialog() method to display an error
message. This showMessageDialog() method has 4 arguments. The first is null 
to display at center, the 2nd argument is calling the getMessage() method from
ArithmeticException class. The message itself is "/ by zero", which tells the 
user why there was an error (because they divided by zero). The 3rd argument
is a String which will be displayed in the title bar, and then the 4th argument
is class field ERROR_MESSAGE, which gives information on what type of dialog
box is being displayed.
*/           
            JOptionPane.showMessageDialog(null, mistake.getMessage(),"Error",
            JOptionPane.ERROR_MESSAGE);
            
//result is then initialized to zero to help handle the exception thrown.          
            result = 0;

        }
/*The 2nd catch block is created with to handle exception data type
NumberFormatException. This catch block is specifically placed to catch errors
that occur when an incorrect format is entered by the user. In this case we are
expecting an int.
*/
       catch(NumberFormatException mistake)
        {
//Similar process as the previous catch block action, however we will let 
//the user know that the error occured because their input was not numeric.
            JOptionPane.showMessageDialog(null,
            "This application only accepts numeric input","Error",
            JOptionPane.ERROR_MESSAGE);
            
        }
//Lastly, another showMessageDialog is used to display what the user entered
//for the numerator and denominator, as well as the result.
        JOptionPane.showMessageDialog(null, numerator + " / " +
          denominator + " = " + result,"Your Results", 
          JOptionPane.INFORMATION_MESSAGE);
        }
    
}
