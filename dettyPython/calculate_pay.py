def calculate_pay(successful):
    if successful < 50:
        rate = 160
    elif successful < 60:
        rate = 200
    elif successful < 70:
        rate = 250
    else:
        rate = 500
    return successful * rate + 5000
print(calculate_pay(80))
print(calculate_pay(25))                    