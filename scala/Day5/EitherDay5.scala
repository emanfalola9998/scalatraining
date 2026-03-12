package Day5

object EitherDay5 {

  // Either[A, B] - can be Left(error) or Right(success)
  // Convention: Left = error, Right = success

  def divide(a: Int, b: Int): Either[String, Double] = {
    if (b == 0) {
      Left("Cannot divide by zero")  // Error case
    } else {
      Right(a.toDouble / b)          // Success case
    }
  }

  def parseInt(s: String): Either[String, Int] = {
    try {
      Right(s.toInt)
    } catch {
      case _: NumberFormatException => Left(s"'$s' is not a valid integer")
    }
  }

  case class User(name: String, age: Int, email: String)

  def validateAge(age: Int): Either[String, Int] = {
    if (age < 0) Left("Age cannot be negative")
    else if (age > 150) Left("Age is unrealistic")
    else Right(age)
  }

  def validateEmail(email: String): Either[String, String] = {
    if (email.contains("@")) Right(email)
    else Left("Invalid email format")
  }

  def createUser(name: String, age: Int, email: String): Either[String, User] = {
    for {
      validAge <- validateAge(age)
      validEmail <- validateEmail(email)
    } yield User(name, validAge, validEmail)
  }

  def main(args: Array[String]): Unit = {
    println("--- Either Basics ---")

    val success = divide(10, 2)
    val failure = divide(10, 0)

    println(s"10 / 2 = $success")  // Right(5.0)
    println(s"10 / 0 = $failure")  // Left(Cannot divide by zero)

    // Pattern matching
    success match {
      case Right(value) => println(s"Success: $value")
      case Left(error) => println(s"Error: $error")
    }

    failure match {
      case Right(value) => println(s"Success: $value")
      case Left(error) => println(s"Error: $error")
    }

    println("\n--- Either Methods ---")

    // map - transforms the Right value
    val doubled = success.map(_ * 2)
    println(s"Doubled: $doubled")  // Right(10.0)

    val failedDouble = failure.map(_ * 2)
    println(s"Failed double: $failedDouble")  // Left(Cannot divide by zero)

    // getOrElse
    println(s"Success value: ${success.getOrElse(0.0)}")
    println(s"Failure value: ${failure.getOrElse(0.0)}")

    // isRight and isLeft
    println(s"success is right: ${success.isRight}")
    println(s"failure is left: ${failure.isLeft}")

    println("\n--- Parsing Example ---")

    val valid = parseInt("42")
    val invalid = parseInt("hello")

    println(s"Parse '42': $valid")      // Right(42)
    println(s"Parse 'hello': $invalid") // Left('hello' is not a valid integer)

    println("\n--- User Validation ---")

    val user1 = createUser("Alice", 25, "alice@example.com")
    println(s"User 1: $user1")  // Right(User(Alice,25,alice@example.com))

    val user2 = createUser("Bob", -5, "bob@example.com")
    println(s"User 2: $user2")  // Left(Age cannot be negative)

    val user3 = createUser("Charlie", 30, "invalid-email")
    println(s"User 3: $user3")  // Left(Invalid email format)

    println("\n--- Chaining Either ---")

    // Calculate: parse two numbers, then divide
    def calculate(a: String, b: String): Either[String, Double] = {
      for {
        num1 <- parseInt(a)
        num2 <- parseInt(b)
        result <- divide(num1, num2)
      } yield result
    }

    println(calculate("10", "2"))     // Right(5.0)
    println(calculate("10", "0"))     // Left(Cannot divide by zero)
    println(calculate("abc", "2"))    // Left('abc' is not a valid integer)
  }
}