# PROGRAM OVERVIEW:
# This program asks the user to enter 5 test scores and displays a letter grade for each grade, and the average grade. 


# Keyword "def" is used to define a function named determine_grades, which takes 1 parameter called grade.
# This function is supposed to return the letter grade based on the numeric score 
def determine_grade(grade):
    
# A list containing each letter grade option is created so that we can pull from it later    
    letter_grades = ["A","B","C","D","F"]
# A variable called letter_grade (which is different from the list "letter_grades") is assigned to an empty string.
# The empty string is a placeholder until each condition is tested and we can reassign a letter grade from the letter_grades list
    letter_grade = ""
    
# The if/elif statements will test the parameter in several condition statements to determine a letter grade
# When a condition is true, it will assign letter_grade chosen from the letter_grades list by referencing its index position in the list 
    if grade >= 90.0:
        letter_grade = letter_grades[0]
    elif grade < 90.0 and grade >=80.0:
        letter_grade = letter_grades[1]
    elif grade < 80.0 and grade >=70.0:
        letter_grade = letter_grades[2]
    elif grade < 70.0 and grade >=60.0:
        letter_grade = letter_grades[3]
    else:
        letter_grade = letter_grades[4]
# the function returns the letter_grade after it is reassigned       
    return letter_grade

# Another function called "calc_average" defined and takes 1 parameter called testScores (a list of scores), which will calculate the average of all the test scores
def calc_average(testScores):

# variable avgScore is assigned to the expression which uses the sum() function to add all the test scores together
# then the sum of testScores is divided by the number of test scores given, which the len() function provides by giving a count of each score in the list
    avgScore = float(sum(testScores))/len(testScores)
    
# a variable "avgLetterGrade" is used to store the result of the call to the determine_grade() function
# the determine_grade() function takes the result of the value in avgScore as its argument
    avgLetterGrade = determine_grade(avgScore)

# the print() function is used to display the values contained in avgScore and avgLetterGrade, tab is used as formatting    
    print("Average score:  ", avgScore, "\t  ",  avgLetterGrade)

# the main() function is defined, and will serve as an application function to call the other functions    
def main():
    
# variable "scores" is created and assigned to an empty list to store the scores that will be given by the user in the program
    scores = []


# a for loop is created to iterate 5 times to get 4 scores
    for x in range(1,6):
# variable "score" is assigned to the input() function which prompts the user to enter a numeric score. 
# the input() function is wrapped in a float to convert to a float type
# each time the loop iterates, "x" will display the number corresponding to the sequence created by range to get 5 scores
        score = float(input("Enter score " + str(x) + ": "))
# the append() function is used to add each score to the scores[] list each time the loop iterates    
        scores.append(score)

# ljust() function is used for formatting the headers to display the score(1-5), a corresponding numeric grade and letter grade    
    print("score".ljust(10), "numeric grade".ljust(16),"letter grade".ljust(20))
    print("------------------------------------------------")
    
# x is assigned to 1 before it is used in a for loop, and will act as a count to correspond with each score(1-5). 
# x is concatenated to the string "score" to display scores 1-5
    x = 1
    
# another for loop is created using the len() function to range a sequence of numbers from 0-6, or the length of the scores[] list  
# the for loop will output each score in the list and display the letter grade for it    
    for i in range(0,5):
        
# for each score in the scores[] list, "i" is a reference to their index position
# the determine_grade() function is also called to return the letter grade for each element in the list
# determine_grade() takes each element in the scores[] list as an argument, referenced as "i" 
            print("score " + str(x) + ": ".ljust(10) + str(scores[i]).ljust(16), determine_grade(scores[i]).ljust(20))
# x is incramented each time the loop iterates so that it will display the correct corresponding score number    
            x = x+1
            
    print("------------------------------------------------")

# the calc_average() function is called which will calculate the average score for all the scores the user has entered. 
# it takes the scored[] list as an argument
    calc_average(scores) #<---------end of the main() function


main() #<---- the main() function is then called and will start the program
