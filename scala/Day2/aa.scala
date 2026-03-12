package Day2

import java.io.FileNotFoundException

object Day5Exercises {

  import scala.util.{Try, Success, Failure}

  // Exercise 1: Safe Division
  // Create a function that safely divides two numbers
  // Return Option[Double] - None if dividing by zero
  def safeDivide(a: Double, b: Double): Option[Double] = {
    // YOUR CODE HERE
    (a,b) match {
      case (_, y) if y == 0 => None
      case (x,y) => Some(x/y)

    }
  }

  // Exercise 2: Find Maximum
  // Given a list of integers, find the maximum
  // Return Option[Int] - None if list is empty
  def findMax(numbers: List[Int]): Option[Int] = {
    // YOUR CODE HERE
    if (numbers.isEmpty){
      None
    }
    else Some(numbers.max)
  }

  // Exercise 3: User Lookup
  // Given a username, return the user's email if found
  case class User(username: String, email: String, age: Int)

  val users = List(
    User("alice", "alice@example.com", 25),
    User("bob", "bob@example.com", 30),
    User("charlie", "charlie@example.com", 35)
  )

  def findEmail(username: String): Option[String] = {
    // YOUR CODE HERE
    val isUsernamePresent =  users.find(user => user.username == username)
    val email = isUsernamePresent.map(user => user.email)
    email
  }

  // Exercise 4: Validate Password
  // Return Either[String, String]
  // Left with error message if invalid, Right with password if valid
  // Rules:
  // - At least 8 characters
  // - Contains at least one digit
  def validatePassword(password: String): Either[String, String] = {
    // YOUR CODE HERE

    if (!password.exists(x => x.isDigit)){
      Left("Password doesn't contain at least one digit")
    }
    else if (password.length < 8){
      Left("Password doesn't contain at least 8 characters")
    }
    else Right("Password has passed validation")

  }

  // Exercise 5: Parse and Calculate
  // Parse two strings as integers, multiply them
  // Return Either[String, Int]
  def parseAndMultiply(a: String, b: String): Either[String, Int] = {
    // YOUR CODE HERE
    // Hint: use for-comprehension with Either
    (a.toIntOption, b.toIntOption) match {
      case (Some(x), Some(y))  => Right(x * y) // When a and b are converted to Options they can only be two values but three combinations hence the three cases we produced.
      case (None, _) => Left("x or y is not an integer")
      case (_, None) => Left("x or y is not an integer")
    }
  }

  // Exercise 6: Safe List Access
  // Get element at index, return None if out of bounds
  def getAtIndex[T](list: List[T], index: Int): Option[T] = {
    // YOUR CODE HERE
    val indicie = list.lift(index)
    indicie
  }

  // Exercise 7: Nested Options
  // Given a list of Options, sum all the values that exist
  def sumOptions(options: List[Option[Int]]): Int = {
    // YOUR CODE HERE
    // Hint: use flatMap or flatten
    val sum = options.flatten.sum
    sum
  }

  // Exercise 8: User Registration
  // Validate username (not empty) and email (contains @)
  // Return Either[String, User] with appropriate error messages
  def registerUser(username: String, email: String, age: Int): Either[String, User] = {
    // YOUR CODE HERE
    (username, email, age) match {
      case (username, _, _) if username.isEmpty => Left("Please enter username")
      case (_, email, _) if !email.contains("@") => Left("Please enter valid email address")
      case (username, email, age) => Right(User(username, email, age))
    }
  }

  // Exercise 9: Safe Square Root
  // Calculate square root, but only for non-negative numbers
  // Return Option[Double]
  def safeSqrt(n: Double): Option[Double] = {
    // YOUR CODE HERE
    if (n < 0 ){
      None
    }
    else {
      Some(math.sqrt(n))
    }
  }

  // Exercise 10: Try with File Operations
  // Simulate reading a file (use Try)
  // If filename contains "error", throw exception
  // Otherwise return "Contents of <filename>"
  def readFileSafe(filename: String): Try[String] = Try {
    // YOUR CODE HERE
    filename match {
      case file if filename.contains("error") => throw new FileNotFoundException("File not found")
      case _ => s"contents of file $filename"
    }

  }

  def main(args: Array[String]): Unit = {
    println("--- Exercise 1 ---")
    println(safeDivide(10, 2))    // Some(5.0)
    println(safeDivide(10, 0))    // None

    println("\n--- Exercise 2 ---")
    println(findMax(List(1, 5, 3, 9, 2)))  // Some(9)
    println(findMax(List()))                // None

    println("\n--- Exercise 3 ---")
    println(findEmail("alice"))     // Some(alice@example.com)
    println(findEmail("dave"))      // None

    println("\n--- Exercise 4 ---")
    println(validatePassword("short"))           // Left(...)
    println(validatePassword("longpassword"))    // Left(...)
    println(validatePassword("password123"))     // Right(password123)

    println("\n--- Exercise 5 ---")
    println(parseAndMultiply("5", "10"))   // Right(50)
    println(parseAndMultiply("5", "abc"))  // Left(...)

    println("\n--- Exercise 6 ---")
    println(getAtIndex(List(1, 2, 3), 1))  // Some(2)
    println(getAtIndex(List(1, 2, 3), 5))  // None

    println("\n--- Exercise 7 ---")
    println(sumOptions(List(Some(1), None, Some(2), Some(3))))  // 6

    println("\n--- Exercise 8 ---")
    println(registerUser("alice", "alice@example.com", 25))  // Right(User(...))
    println(registerUser("", "alice@example.com", 25))       // Left(...)

    println("\n--- Exercise 9 ---")
    println(safeSqrt(16))   // Some(4.0)
    println(safeSqrt(-4))   // None

    println("\n--- Exercise 10 ---")
    println(readFileSafe("data.txt"))    // Success(...)
    println(readFileSafe("error.txt"))   // Failure(...)
  }
}