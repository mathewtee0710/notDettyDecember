def second_largest(numbers):
    largest = numbers[0]
    second = numbers[0]
    for num in numbers:
        if num > largest:
            second = largest
            largest = num
        elif num > second and num != largest:
            second = num
    return second
print(second_largest(10, 20, 5, 15, 8))                