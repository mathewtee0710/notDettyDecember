import random
counts = [0] * 13
for number in range(36000000):
	dice1 = random.randint(1, 6)
	dice2 = random.randint(1, 6)
	total = dice1 + dice2
	counts[total] += 1
print("Sum\tFrequency")
for number in range(2, 13):
	print(number, "\t", counts[number])
