def addition(n1, n2):
    return n1 + n2

def subtraction(n1, n2):
    return n1 - n2

def multiplication(n1, n2):
    return n1 * n2

def division(n1, n2):
    return n1 / n2

print("Choose operation -\n"
      "1. Addition\n"
      "2. Subtraction\n"
      "3. Multiplication\n"
      "4. Division\n")

sel = int(input("Choose operation (1-4): "))

n1 = int(input("Input first number: "))
n2 = int(input("Input second number: "))

if sel == 1:
    print(n1, "+", n2, "=", addition(n1, n2))
elif sel == 2:
    print(n1, "-", n2, "=", subtraction(n1, n2))
elif sel == 3:
    print(n1, "*", n2, "=", multiplication(n1, n2))
elif sel == 4:
    print(n1, "/", n2, "=", division(n1, n2))
else:
    print("Invalid Input")