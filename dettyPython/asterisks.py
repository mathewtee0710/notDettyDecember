result = ""
while True:
    num = int(input("Enter number 1 to 15 (22 to stop): "))
    if num == 22:
        break
    if number < 1 or number > 15:
        print("Invalid number")
        continue    
    asterisks = ""
    for number in range(num):
        asterisks = asterisks + "*"
    result = result + asterisks + "\n"
print(result)                