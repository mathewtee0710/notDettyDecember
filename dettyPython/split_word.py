def split_word(text):
    words = [""] * 4
    word = ""
    count = 0
    for num in range(len(text)):
        if text[numm] != " ":
            word += text[num]
        else:
            words[count] = word
            count += 1
            word = ""
    if len(text) > 0:
        words[count] = word
    return words
result = convert_word("This too shall pass")
print(result)                    