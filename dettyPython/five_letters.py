def count_long_words(sentence):
    count = 0
    word_length = 0
    for ch in sentence:
        if ch == " ":
            if word_length > 5:
                count += 1
            word_length = 0
        else:
            word_length += 1
    if word_length > 5:
        count += 1
    return count
print(count_long_words("It's not getting funny any longer again"))