# PROGRAM OVERVIEW:
# This program assigns a predetermined rate to a package based on how much it weighs. The users enters the weight of 
# the package and then it displays the Shipping Charges.
# Rates are determined by:

# 2 lbs or less = $1.50/ lb
# Over 2 lbs but less than 6lbs = $3.00/lb
# Over 6 lbs but less than 10 lbs = $4.00/lb
# Over 10 lbs = $4.75/ lb


# variable weight is assigned to the input() function that prompts the user for the weight of the package. 
# the input() function is wrapped in a float() so that the input will be converted to a float
weight = float(input("Enter the weight of the package: "))

# maxWeight variable is now assigneed to the weight variable. 
    # We will use maxWeight in our decision structure to calculate the shipping charge based on the weight of the package
maxWeight = weight

# We use if and elif for our decision structure. 
# The first if statement tests the condition if maxWeight is less than or equal to 2.0 (pounds)
    # if the condition is true, then our variable ratePerLb is assigned to 1.5 ($1.50/lb)
    # ..and the variable shipping calculates the shipping charge by multiplying the maxWeight by the newly assigned ratePerLb
if (maxWeight <= 2.0):
    ratePerLb  = 1.5
    shipping = maxWeight*ratePerLb
    
# If the above condition tests false, then the program moves onto the elif statement
# The elif statement tests the condition if maxWeight is greater than 2.0 (pounds) AND if maxWeight is less than or equal to 6.0 (pounds)
    # The elif condition is only true when both conditions in parantheses tested are true
    # If both are true, ratePerLb is assigned to a different rate at 3.0($3.00/lb)
    #...and the shipping variable is assigned to the maxWeight multiplied by the newly assigned ratePerLb value
elif (maxWeight > 2.0 and maxWeight <=6.0):
    ratePerLb = 3.0
    shipping = maxWeight*ratePerLb

#this elif condition is similar to the above elif statement, and only executes if the previous if and elif statements are false
# If works in the same way, but will assign new values to our variables to calculate a different shipping charge
elif (maxWeight > 6.0 and maxWeight <=10.0):
    ratePerLb = 4.0
    shipping = maxWeight*ratePerLb
    
# The else statement is the last statement, and only execute if all other condition statements are false. 
# This will execute because there is no other choice
    # It is meant to calculate shipping charges for any value above 10(pounds) assigned to the maxWeight
else:
    ratePerLb = 4.75
    shipping = maxWeight*ratePerLb
 
    # Print() function is used to display the shipping charge calcuated from our decision structure
print("Shipping Charge: $", shipping)
