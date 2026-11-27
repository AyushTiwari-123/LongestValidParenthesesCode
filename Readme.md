# Longest Valid Parentheses

A Java solution to find the length of the longest valid parentheses substring using a stack.

### How it works
- Use a stack to store the indices of opening parentheses.
- Match each closing parenthesis with an opening one.
- Calculate the length of valid substrings and keep track of the maximum length.
- Return the longest valid length.

### Example
Input: `)()())`

Output: `4`

### Complexity
- Time: O(n)
- Space: O(n)

### Run the code
```bash
javac Main.java
java Main
```

Enter a string containing only `(` and `)` to get the result.