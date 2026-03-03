/**************************************
* Program Explanation
* 
* The program prompts the user to enter a number between 1 and 3. 
* If the user enters a value that is not within the upper limit and lower limit,
* then the program will output the entered value by the user and ask 
* the user to input the correct value within the limits.
* 
* 
**************************************/
//Using the exercise5 package to retrieve the Exercise5 class
package exercise5;

//we import the Scanner class so that the user can interact with the program
import java.util.Scanner;
public class Exercise5
{

 /*
 Declared variables int because the user is supposed to enter whole numbers, 
 1-3. userEntry will be the variable that holds the new Scanner object, 
 userInput, that allows the user to interact with the program.
    
UPPERLIMIT and LOWERLIMIT are declared as constants using final because the
boundaries for which the user is asked to follow, by only entering numbers that
fall between 1 and 3, will not change throughout the program. 
*/
    public static void main(String[] args) 
    {
      int userEntry;
      final int UPPERLIMIT;
      final int LOWERLIMIT;
      UPPERLIMIT = 3;
      LOWERLIMIT = 1; 
      
//Created new Scanner object as userInput, which will allow the user to
//enter in numbers using their input device, which lets them interact with 
//the program. 
      Scanner userInput = new Scanner(System.in);

//Prompts the user to enter in a number between 1 and 3. userEntry is assigned
//to the Scanner object userInput that was previously created.
//userInput is followed by nextInt() method, which allows the Scanner
//to read the userInput as a int 

      System.out.println("Please enter a number between 1 and 3: ");
      userEntry = userInput.nextInt(); 
 
/* Created a while loop that will prompt the user to re enter their number if
they enterted a number that was not between 1 and 3. The while loop's 
condition is that if userEntry is less than LOWERLIMIT, or greater than
UPPERLIMIT then the loop will execute. It does this by first retrieving the
first input from userEntry, which is the priming read, which will be
determine if the loop will execute or not. The condition is evaluated each time
to determine if the value has changed and if the loop needs to execute again.
 */
    while(userEntry < LOWERLIMIT || userEntry > UPPERLIMIT)
    {
      System.out.println("You entered:" + userEntry);
      System.out.println("Please re enter a number between 1 and 3");
      userEntry = userInput.nextInt();
    }
/*The second while loop was created with the condition that if userEntry is 
greater than or equal to the LOWERLIMIT and  less than or equal to the
UPPERLIMIT, it will print out a thank you message for the user, indicating that
the correct values were put in by the user. I used keyword break; so that the
loop would not repeat itself. 
*/    
    while(userEntry >= LOWERLIMIT && userEntry <= UPPERLIMIT)
    {
      System.out.println("You entered: " + userEntry);
      System.out.println("Thank you for participating");
      break;
    }
    }
}
