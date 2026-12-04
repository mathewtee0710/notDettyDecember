def string_lengths(words):
    result = []
    for word in words:
        if word != "" and word != " ":
            result.append(len(word))
    return result
print(string_lengths(["Dubem", "Zeal", "Motun", " ", "Korede", "Basit"]))            