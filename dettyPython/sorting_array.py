def merge_sorted(array1, array2):
    result = [0] * (len(array1) + len(array2))
    num = 0
    number = 0
    for digit in range(len(result)):
        if number >= len(array2):
            result[digit] = array1[num]
            num += 1
        elif num >= len(array1):
            result[digit] = array2[number]
            number += 1
        elif array1[num] < array2[number]:
            result[digit] = array1[num]
            num += 1         
        else:
            result[digit] = array2[number]
            number += 1
    return result

print(merge_sorted([1, 3, 5], [2, 4, 6]))            