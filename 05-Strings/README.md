# Strings in Java

This section covers important String concepts and interview problems.

---

## 5.1 What are Strings?

A String is a sequence of characters used to store text.

Example:

String name = "Aditya";

Strings in Java are objects of the String class.

---

## 5.2 Input / Output

Example:

Scanner sc = new Scanner(System.in);
String name = sc.nextLine();

System.out.println(name);

---

## 5.3 String Length

Use the length() method.

Example:

String str = "Hello";

str.length() → 5

---

## 5.4 String Concatenation

Joining two strings together.

Example:

String first = "Aditya";
String last = "Engineer";

String result = first + " " + last;

---

## 5.5 charAt() Method

Returns character at specific index.

Example:

String str = "Hello";

str.charAt(1) → 'e'

---

## 5.8 compareTo()

Compares two strings lexicographically.

Example:

"A".compareTo("B") → negative

"B".compareTo("A") → positive

"A".compareTo("A") → 0

---

## 5.9 substring()

Extracts part of a string.

Example:

String str = "HelloWorld";

str.substring(0,5) → Hello

---

## 5.11 Why Strings are Immutable?

Strings cannot be modified after creation.

Example:

String str = "Hello";

str = str + " World";

Instead of modifying the original string, a new string object is created.

Benefits:
• Security
• Thread safety
• Memory optimization

---

## 5.12 StringBuilder

Used for mutable strings (efficient modifications).

Example:

StringBuilder sb = new StringBuilder("Hello");

sb.append(" World");

System.out.println(sb);
