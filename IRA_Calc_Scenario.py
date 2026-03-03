# PROGRAM EXERCISE
# This program calculates the total amount invested in 2 different IRA's using the following scenario:
# Earl and Larry both begin full time jobs in January 2015 and plan to retire in January 2063.
# They both contribute to an IRA that earns 4% interest compounded annually. However, Earl starts contributing 
# to his IRA immediately and deposits 5,000 dollars each year for 15 years, leaving the money to collect interest 
# for the remaining years. Larry waits 15 years before contributing, and contributes 5,000 dollars each year until
# he retires. Applying appropriate loops and structures calculate and display the total amount of money each person 
# contributed to their IRA and the total amount of money in each IRA upon retirement 


#function interestCalc is created to calculate the compounded interest annually respective to principal amount or amount invested annually

#       p = principal, r=annual interst rate, m= times interest is compounded per year, t=number of years
def interestCalc(p, r, t, m=1): # "m" always equals 1 in this case, so it has a default value of 1
    amount = p* ((1+r) **t) #the function assigns variable "amount" to the formula which calculates the future value with compounded interest
    return amount # "amount" is then returned

# (2063 - 2015) = 48 yrs until retirement

earlsYrsOfDeposit = 15 #Earl contributes to his IRA for the first 15 years out of the 48 years until retirement
larrysYrsOfDeposit = 33 #Larry contributes to his IRA for 33 years (48 yrs - 15 yrs he waited until contributing)
principal = 5000 # They deposit 5000 each year they contribute to their IRA's

print("AMOUNTS DEPOSITED")
earlsAmount = principal * earlsYrsOfDeposit # In total, Earl contributed $5000 for 15 yrs (5000*15)
larrysAmount = principal * larrysYrsOfDeposit #In total, Larry contributed $5000 for 33 yrs (5000*33)
print("Earl: ${0:,.2f}".format(earlsAmount), "\tLarry : ${0:,.2f}".format(larrysAmount))

balance = 0 #balance is initially assigned to zero to indicate a $0 balance before deposits
for x in range(0,15): #for loop is created to iterate 15 times representing each year Earl contributes to his IRA
    
# For the first iteration, balance begins at zero.  
# Then for each iteration after, balance is reassigned a new balance plus the principal of $5000
    balance = balance + principal 

# A new balance is determined for each iteration by calling the interestCalc function  
# The interestCalc function takes in the newly assigned balance at each iteration, the annual interest rate..
#..and takes only 1 year for the parameter "t" because we only want the compounded interest year by year instead of all at once
    balance = interestCalc(balance, 0.04, 1) 
    
# After exiting the loop, we must call the interestCalc function again to calculate the compounded amount after Earl stops making contributions to the IRA  
earlsEndingAmount = interestCalc(balance, 0.04,32)


balance2 = 0
for x in range(0,32): #for loop will iterate 33 times for each year Larry contributed to his IRA
    balance2 = balance2 + principal 
    balance2 = interestCalc(balance2, 0.04, 1) 
    
# Here, we don't need to compound the amount again since Larry started the last 33 years before retirement instead of from year 0
# This time, we are just adding the principal of $5000 to the last assigned value for "balance2"
larrysEndingAmount = balance2 + principal 

print("AMOUNTS IN IRA UPON RETIREMENT")
print("Earl: ${0:,.2f}".format(earlsEndingAmount), "\tLarry : ${0:,.2f}".format(larrysEndingAmount))

