num = int(input("Enter a number: "))
is_prime = True
if num < 2:
    is_prime = False
else:
    for number in range(2, num):
        if num % number == 0:
            is_prime = False
            break
if is_prime:
    print(num, "is a prime number")
else:
    print(num, "is not a prime number")
print("Prime numbers from 1 to", num, ":")
for digit in range(2, num + 1):
    prime = True
    for number in range(2, digit):
        if digit % number == 0:
            prime = False
            break
        if prime:
            print(digit)                            