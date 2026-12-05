def find_index(array, value):
    for number in range(len(array)):
        if array[number] == value:
            return number
    return -1

print(find_index([10, 20, 30, 40], 30)) 
print(find_index([10, 20, 30, 40], 99))