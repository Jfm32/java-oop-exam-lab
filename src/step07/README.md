# Step 07 · Exceptions (Session 3)

**Purpose:** fail loudly and precisely, and always clean up.

**Build**
- `class NotEnoughCreditException extends Exception` (constructor takes the message)
- `class Account`: `Account(int balance)`, `int getBalance()`, `void withdraw(int amount)`
  - `amount <= 0` throws `IllegalArgumentException`
  - `amount > balance` throws `NotEnoughCreditException` with message `balance is 60` (the current balance)
- `class Atm`:
  - `static String withdraw(Account a, int amount)` returns `OK`, `REFUSED: <message>` or `INVALID`
  - `static int attempts()` counts every call; increment it in `finally`
- `class Lines`: `static String firstLine(Reader source)` returns the first line, `""` if empty, `ERROR` on `IOException`. Use try-with-resources with a `BufferedReader`.

**Exam traps:** checked exceptions need `throws` or `catch`. Catch the more specific type first.
