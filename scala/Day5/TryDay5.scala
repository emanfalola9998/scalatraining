package Day5

object TryDay5 {

  import scala.util.{Try, Success, Failure}

  // Try wraps operations that might throw exceptions
  def parseIntSafe(s: String): Try[Int] = Try(s.toInt)

  def readFile(filename: String): Try[String] = Try {
    // Simulating file reading
    if (filename.isEmpty) throw new IllegalArgumentException("Filename cannot be empty")
    if (filename == "missing.txt") throw new java.io.FileNotFoundException("File not found")
    s"Contents of $filename"
  }

  def main(args: Array[String]): Unit = {
    println("--- Try Basics ---")

    val success = parseIntSafe("42")
    val failure = parseIntSafe("hello")

    println(s"Parse '42': $success")      // Success(42)
    println(s"Parse 'hello': $failure")   // Failure(java.lang.NumberFormatException)

    // Pattern matching
    success match {
      case Success(value) => println(s"Parsed: $value")
      case Failure(exception) => println(s"Error: ${exception.getMessage}")
    }

    failure match {
      case Success(value) => println(s"Parsed: $value")
      case Failure(exception) => println(s"Error: ${exception.getMessage}")
    }

    println("\n--- Try Methods ---")

    // map
    val doubled = success.map(_ * 2)
    println(s"Doubled: $doubled")  // Success(84)

    // getOrElse
    println(s"Value or default: ${failure.getOrElse(0)}")

    // toOption - convert Try to Option
    println(s"As Option: ${success.toOption}")  // Some(42)
    println(s"As Option: ${failure.toOption}")  // None

    // recover - handle specific failures
    val recovered = failure.recover {
      case _: NumberFormatException => 0
    }
    println(s"Recovered: ${recovered}")  // Success(0)

    println("\n--- File Reading Example ---")

    val file1 = readFile("data.txt")
    val file2 = readFile("")
    val file3 = readFile("missing.txt")

    println(file1)  // Success(Contents of data.txt)
    println(file2)  // Failure(IllegalArgumentException)
    println(file3)  // Failure(FileNotFoundException)

    // Handle different error types
    file2.recover {
      case _: IllegalArgumentException => "Empty filename provided"
      case _: java.io.FileNotFoundException => "File not found"
    }.foreach(println)

    println("\n--- Try vs Either ---")

    // Convert Try to Either
    val asEither1 = success.toEither  // Right(42)
    val asEither2 = failure.toEither  // Left(NumberFormatException)

    println(s"Try as Either: $asEither1")
    println(s"Try as Either: $asEither2")

    // Try is better for exceptions, Either is better for domain errors
  }
}
