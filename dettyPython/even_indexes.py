def even_indexes(word):
    for number in range(len(word)):
        if number % 2 == 0:
            print(word[number])

print_even_indexes("challant")