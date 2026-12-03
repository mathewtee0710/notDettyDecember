balance = 1000

while True:
    print("1. Deposit  2. Withdraw  3. Check Balance  4. Exit")
    choice = int(input("Choose: "))

    match choice:
        case 1:
            amount = int(input("Deposit amount: "))
            balance = balance + amount
            print("New balance:", balance)
        case 2:
            amount = int(input("Withdraw amount: "))
            if amount > balance:
                print("Not enough balance")
            else:
                balance = balance - amount
                print("New balance:", balance)
        case 3:
            print("Balance:", balance)
        case 4:
            print("Bye")
            break