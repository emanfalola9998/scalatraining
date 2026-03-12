package Day2

object FunctionsDay2 {

  def greet(name: String): String = {
    s"Hello, $name"
  }

  def add(x:Int, y:Int): Int = {
    x + y
  }

  def multiply(x: Int, y: Int): Int = x * y

  def power(base: Int, exponent: Int = 2): Int = {
    math.pow(base, exponent).toInt
  }

  def printSquare(n: Int): Unit = {
    println(s"The square of $n is ${n * n}")
  }

  def main(args: Array[String]): Unit = {
    println(greet("Alice"))
    println(add(5,3))
    println(multiply(4,7))

    println(power(5))
    println(power(5,3))

    printSquare(6)
  }
}
