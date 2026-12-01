def to_uppercase(text):
    result = ""
    for letter in text:
        if 'a' <= letter <= 'z':
            result = result + chr(ord(letter) - 32)
        else:
            result = result + letter
    return result
word = input("Enter text: ")
print(to_uppercase(word))               