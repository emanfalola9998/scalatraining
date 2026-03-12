package Day2

object Day2Exercises {

  // Exercise 1: Temperature Converter
  // Create a function that converts Celsius to Fahrenheit
  // Formula: F = (C * 9/5) + 32
  def celsiusToFahrenheit(celsius: Double): Double = {
    // YOUR CODE HERE
    (celsius * 9/5) + 32
  }

  // Exercise 2: Max of Three
  // Create a function that returns the maximum of three numbers
  def maxOfThree(a: Int, b: Int, c: Int): Int = {
    // YOUR CODE HERE
    val max = if (a >= b && a >= c) a
    else if (b >= a && b >= c) b
    else c
    max

    val maxNumber: Int = (a,b,c) match {
      case (x,y,z) if x >= y && x >= z => x
      case (_, y, z) if y >= z => y
      case (_,_,z) => z
    }
    maxNumber

  }

  // Exercise 3: String Repeater
  // Create a function that takes a string and a number,
  // and returns the string repeated that many times
  def repeatString(str: String, times: Int): String = {
    // YOUR CODE HERE
    str.repeat(times)
  }

  // Exercise 4: Apply Twice
  // Create a function that applies a function twice to a value
  // Example: applyTwice(x => x + 1, 5) should return 7
  def applyTwice(f: Int => Int, x: Int): Int = {
    // YOUR CODE HERE
    f(f(x))
  }

  // Exercise 5: List Operations
  // Given this list, perform the operations in main()
  val numbers = List(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

  def main(args: Array[String]): Unit = {
    // Test Exercise 1
    println(s"25°C in Fahrenheit: ${celsiusToFahrenheit(25)}")

    // Test Exercise 2
    println(s"Max of 5, 12, 8: ${maxOfThree(5, 12, 8)}")

    // Test Exercise 3
    println(s"Repeat 'Ha' 3 times: ${repeatString("Ha", 3)}")
//
//    // Test Exercise 4
    println(s"Apply add 1 twice to 5: ${applyTwice(x => x + 1, 5)}")
//
//    // Exercise 5a: Filter numbers greater than 5
    val greaterThanFive = numbers.filter(_ > 5) // YOUR CODE HERE
    println(s"Numbers > 5: $greaterThanFive")
//
//    // Exercise 5b: Square each number
    val squared = numbers.map(x => x*x)  // YOUR CODE HERE
    println(s"Squared: $squared")
//
//    // Exercise 5c: Sum of all odd numbers
    val sumOfOdds = numbers.filter(x => x % 2 != 0) // YOUR CODE HERE
    println(s"Sum of odds: $sumOfOdds")
//
//    // Exercise 5d: Chain operations - get even numbers, double them, sum them
    val chainedResult = numbers.filter(x => x % 2 == 0).map(x => x * 2).sum // YOUR CODE HERE
    println(s"Evens doubled and summed: $chainedResult")
  }
}