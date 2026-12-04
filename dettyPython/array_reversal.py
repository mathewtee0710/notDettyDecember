def reverse_array(array):
    for number in range(len(arr) // 2):
        num = len(array) - 1 - number
        array[number] = arrar[number] + array[num]
        array[num] = array[number] - array[num]
        array[number] = array[number] - array[num]
    return array
print(reverse_array([1, 2, 3, 4, 5]))