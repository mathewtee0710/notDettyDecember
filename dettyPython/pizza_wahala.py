people = int(input("Number of people: "))
pizza_type = input("Pizza type (Sapa size / Small Money / Big Boys / Odogwu): ")
if pizza_type == "Sapa size":
    slices = 4
    price_per_box = 2500
elif pizza_type == "Small Money":
    slices = 6
    price_per_box = 2900
elif pizza_type == "Big Boys":
    slices = 8
    price_per_box = 4000
else:
    slices = 12
    price_per_box = 5200
boxes = people // slices
if people % slices != 0:
    boxes = boxes + 1
leftover = boxes * slices - people
price = boxes * price_per_box

print("Number of boxes of pizza to buy =", boxes, "boxes")
print("Number of leftover slices after serving =", leftover, "slices")
print("Price =", price)                                