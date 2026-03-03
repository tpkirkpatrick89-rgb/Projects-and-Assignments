/**************************************
* Program Explanation
* 
* The program is designed to first see if the user gets a commission, and
* which commission the user will receive based on their sales amount. 
* After the user provides their sales information, the program will 
* automatically calculate their commission dollar amount with the
* commission rate that was assigned to the user. 
* 
**************************************/

//Using the exercise4 package to retrieve our Exercise4 class
package exercise4;

//we import the Scanner class so that the user can interact with the program
import java.util.Scanner;
public class Exercise4 
{
        
    public static void main(String[] args) 
    {
    /*Declared both the lower and higher tier sales amounts and
    commission rates as constants because those will not change since they are
    the primary factors in our decision structures. All variables are doubles
    since we are using sales data.
        
    Declared variables for the saleAmount, which will be the information we get
    from the user on how much their sales were. commissionRate was declared, 
    which will be assigned to either our LOW_COMM or HIGH_COMM variables after
    our decision structure makes an evaluation. commissionDollarAmount was 
    declared, and later be used to hold the calculated dollar amount of the 
    users commission.
    */
        final double LOW_SALES = 3000;
        final double LOW_COMM = .10;
        final double HIGH_SALES = 5000;
        final double HIGH_COMM = .20;
        double commissionRate = 0;
        double saleAmount;
        double commissionDollarAmount;
        double commissionRateCalculated;
               
    //Created new Scanner object as userInput, which will allow the program to
    //use information provided by the users input device (keyboard)
        Scanner userInput = new Scanner(System.in);
        
    //Provided a summary of what the program will do, and provides information
    //to the user about what criteria is used to determine their commission 
    //amount. 
        System.out.print(" With a weekly sales amount of more than $3000\n" +
       "and less that $5000, you will receive a 10% commission bonus. If \n" +
       "weekly sales amount to $5000 or greater, than you will receive a\n" +
       "20% commission bonus. Let me calculate your bonus with the\n" + 
       "following information: \n");
        
    //ASCII borders
        System.out.println("==================================================");
    
    //Prompts the user to enter in their sales amount. saleAmount is 
    //initialized to the Scanner object userInput that was previously created.
    //userInput is followed by nextDouble() method, which allows the Scanner
    //to read the userInput as a double
         System.out.print("What was your sales amount this week?: $");
            saleAmount = userInput.nextDouble();
            
    //ASCII borders        
        System.out.println("==================================================");
                  
            
    /*Used nested if...else statements to implement my decision structure. 
    if is followed by the boolean expression, (saleAmount < LOW_SALES), which
    compares the values the variables hold, and decides if it is true or false
    in order to determine which action to take next. It is asking if the 
    value for saleAmount is less than the value for LOW_SALES. If true, then
    the next action will be to output the println() right below it, which lets
    the user know that because their saleAmount is less than the LOW_SALES value
    of $3000, they do not qualify to receive a commission. I asked in this 
    order, as to avoid the commissionRate being assigned incorrectly. 
    */      
    
        if(saleAmount < LOW_SALES)
        {
            System.out.println("You do not recieve a commission.");
        }
    /*the program will jump to the "else" part of the if...else statement if
    the first boolean expression evaluates to be false. Inside the "else" is
    another if...else statement, which will make another decision before taking
    further action. It asks if the saleAmount is less than HIGH_SALES. If true,
    the commissionRate is assigned to the LOW_COMM commission rate. If false,
    the program jumps to the "else" associated with the inner if...else 
    statement, which automatically assigns the commissionRate to HIGH_SALES,
    since there are no other options left and no other decisions to make.
    */
        else
            if(saleAmount < HIGH_SALES)
            {
                commissionRate = LOW_COMM;
            }       
            else
            { 
                commissionRate = HIGH_COMM;
            }
        
    /*commissionDollarAmount variable is then initialized to the
    calculateCommission() method that was created below the Main() method, 
    which calculates the commission dollar amount. commissionDollarAmount is
    used as reference in our printf() method, so that the user can see how much
    commission they receive.
    commissionRateCalculated variable is also initialized to the method,
    calculateCommissionPercent(), so that the user can see their commission 
    as a correctly formatted percentage.
    */
        commissionDollarAmount = calculateCommission(saleAmount,
            commissionRate);
        
        commissionRateCalculated = calculateCommissionPercent(commissionRate); 

      
    /*Used printf() methods to format the salesAmount and commissionDollarAmount
    as currency. All 3 print() methods will give the user back the information
    they provided the program, with the calculations the program did. 
    */       
       System.out.printf("Your sales are $%.2f\n", saleAmount);
       System.out.println("Your commission rate is %" 
               + commissionRateCalculated); 
       System.out.printf("Expect to see a commission of $%.2f\n",
       commissionDollarAmount); 
                
    }  
    
   /*Created 2 methods. calculateCommission has 2 parameters, "saleAmount"
    and "commissionRate", and will multiply the commission rate by the sales
    to calculate the total commission dollar amount. Within the method, 
    newSaleAmount, newCommissionRate, and calculatedCommission are all declared,
    which will hold the saleAmount and commissionRate variables, and
    the calculated commission. return is used to return data back to 
    calculatedCommission.
    */ 
    public static double calculateCommission(double saleAmount, 
            double commissionRate)
  {
    double newSaleAmount;
    double newCommissionRate; 
    double calculatedCommission;
    
    newSaleAmount = saleAmount;
    newCommissionRate = commissionRate;
    
    calculatedCommission = (newSaleAmount*newCommissionRate);
    
    return calculatedCommission;
   
  }
    /*The 2nd method created, calculateCommissionPercent
    will have only 1 parameter, "commissionRate", and will be used to
    multiple the commissionRate by 100, in order to correctly display the
    commission percentage. Declared commissionPercentage, a constant called
    MULTIPLIER (which always stays at 100), and another variable called
    calculatedCommissionPercentage, that will hold the calculations made.
    */ 
    
    public static double calculateCommissionPercent(double commissionRate)
         
  {
    double commissionPercentage;
    final double MULTIPLIER;
    double calculatedCommissionPercentage;
    
    commissionPercentage = commissionRate;
    MULTIPLIER = 100;
    
    calculatedCommissionPercentage = commissionPercentage*MULTIPLIER;
   
    
    return calculatedCommissionPercentage;
    }
}   
    
