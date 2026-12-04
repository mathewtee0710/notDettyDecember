def even_or_odd(numbers):
    result = []
    for num in numbers:
        if num % 2 == 0:
            result.append(True)
        else:
            result.append(False)
    return result
print(even_or_odd([1, 2, 3, 4, 5, 6, 7, 8, 9, 10]))               