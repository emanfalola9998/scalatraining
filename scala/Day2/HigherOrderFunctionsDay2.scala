package Day2

object HigherOrderFunctionsDay2 {

  // Function that takes another function as a parameter

  def applyOperation(x:Int, y:Int , operation: (Int, Int) => Int): Int = {
    operation(x,y)
  }

  // Function that returns a function
  // makeMultiplier takes an Int called factor and it returns a function that returned function takes an Int and returns an Int
  def makeMultiplier(factor: Int): Int => Int = {
    (x: Int) => x * factor
  }

  def main(args: Array[String]): Unit = {
    // Pass functions as parameters
    val sum = applyOperation(10, 5, (a, b) => a + b)
    // same as
    // val add = (a: Int, b: Int) => a + b  // define it separately
    //    val sum = applyOperation(10, 5, add)
    val product = applyOperation(10, 5, (a, b) => a * b)
    // same as
    // val multiply = (a: Int, b: Int) => a * b
    // val product = applyOperation(10, 5, multiply)
    val difference = applyOperation(10,5, (a,b) => a - b)

    println(s"Sum: $sum")
    println(s"Product: $product")
    println(s"Difference: $difference")

    val double = makeMultiplier(2)   // double is now the function: (x: Int) => x * 2

    val triple = makeMultiplier(3)   // triple is now the function: (x: Int) => x * 3


    println(s"Double of 5: ${double(5)}") // 10 -- need to insert a number into double as its a function not a value
    println(s"Triple of 5: ${triple(5)}") // 15
  }

}
