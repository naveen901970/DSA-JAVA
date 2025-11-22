Here's a clean, easy-to-remember shortcut sheet (or crash summary) of Python string basics and methods — based on what you tried to write. I'll correct and format it properly for you:

🧵 String Basics in Python
📌 What is a string?
A string is a sequence of characters.

It can be defined using single ' ' or double " " quotes.

python
Copy
Edit
name = "hello"
name = 'naveen'
❗ Strings are immutable
You cannot change characters in a string once it's created.

python
Copy
Edit
s = "hello"
s[0] = "H"  # ❌ Error
🔧 Common String Methods
Method	Purpose
s.upper()	All uppercase
s.lower()	All lowercase
s.swapcase()	Switch case (UPPER → lower, lower → UPPER)
s.capitalize()	Capitalizes first letter
s.title()	Capitalizes each word
s.startswith("n")	Checks if string starts with "n"
s.endswith("e")	Checks if string ends with "e"
s.replace("l", "t")	Replace all "l" with "t"
s.find("l")	Returns index of first occurrence of "l"
s.rfind("l")	Returns index of last occurrence of "l"
s.index("l")	Like find() but raises error if not found
s.isalpha()	True if only letters (a-z, A-Z)
s.isdigit()	True if only digits (0–9)
s.isdecimal()	True if only decimal characters (like "72")
s.isalnum()	True if only letters and digits
s.strip()	Removes leading and trailing spaces
s.split()	Splits string into list by spaces
' '.join(list)	Joins list into string with spaces

🔣 String Constants from string module
python
Copy
Edit
import string

string.ascii_letters   # abc...XYZ
string.ascii_lowercase # abc...
string.ascii_uppercase # ABC...
string.digits          # 0123456789
string.hexdigits       # 0123456789abcdefABCDEF
string.octdigits       # 01234567
string.punctuation     # !"#$%&'()*+,-./:;<=>?@[]^_`{|}~
🔍 max() and min() with strings
python
Copy
Edit
max("python")  # → 'y'
min("python")  # → 'h'
✂️ Slicing (Splice)
python
Copy
Edit
s = "hello"

s[0]     # 'h' (1st character)
s[1:4]   # 'ell' (from index 1 to 3)
s[:3]    # 'hel' (start to index 2)
s[2:]    # 'llo' (index 2 to end)
s[-1]    # 'o' (last character)
🔁 Loop through string
python
Copy
Edit
for ch in "hello":
    print(ch)
✅ Examples
python
Copy
Edit
name = "Hello123"

name.isalpha()     # False
name.isdigit()     # False
name.isalnum()     # True
name.startswith("H")  # True
name.endswith("3")    # True

"hello".replace("l", "t")  # 'hetto'
Let me know if you'd like this as a PDF or notebook format — or want quiz-style practice!








Compare with Claude




Tools


No file chosenNo file chosen
ChatGPT can 