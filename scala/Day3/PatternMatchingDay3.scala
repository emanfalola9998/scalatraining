package Day3

// Have to define val next to name as its not a caseclass so its not automatically initialised 
class Cat(val name:String) {
  def greeting(): String = {
    s"Hello my name is ${name}"
  }
}

object PatternMatchingDay3 {

  def describeNumber(n: Int): String = n match {
    case 0 => "Zero"
    case 1 => "One"
    case 2 => "Two"
    case _ => "Some other number"
  }

  // Pattern matching with conditions (guards)
  def classifyNumber(n: Int) : String = n match {
    case x if x < 0 => "Negative"
    case 0 => "Zero"
    case x if x > 0 && x < 10 => "Single digit positive"
    case x if x >= 10 && x < 100 => "Double digit"
    case _ => "Large Number"
  }

  // Pattern matching returns values (everything is an expression!)
  def getGrade(score: Int): String = score match {
    case s if s >= 90 => "A"
    case s if s >= 80 => "B"
    case s if s >= 70 => "C"
    case s if s >= 60 => "D"
    case _ => "F"
  }

  // Pattern matching on types
  def describeType(x: Any): String = x match {
    case i: Int => s"Integer: $i"
    case s: String => s"String: $s"
    case d: Double => s"Double: $d"
    case b: Boolean => s"Boolean: $b"
    case c: Cat => s"This is the Class type we have also accessed its greeting method: ${c.greeting()}"
    case _ => "Unknown type"
  }

  // Pattern matching on lists
  def describeList(list: List[Int]): String = list match {
    case Nil => "Empty list"
    case head :: Nil => s"Single element: $head"
    case head :: tail => s"Head: $head, Tail: $tail"
  }

  def main(args: Array[String]): Unit = {
    println("--- Basic Pattern Matching ---")
    println(describeNumber(0))
    println(describeNumber(1))
    println(describeNumber(42))

    println("\n--- Pattern Matching with Guards ---")
    println(classifyNumber(-5))
    println(classifyNumber(0))
    println(classifyNumber(7))
    println(classifyNumber(42))

    println("\n--- Grade Calculator ---")
    println(s"Score 95: ${getGrade(95)}")
    println(s"Score 73: ${getGrade(73)}")
    println(s"Score 55: ${getGrade(55)}")

    println("\n--- Type Matching ---")
    println(describeType(42))
    println(describeType("Hello"))
    println(describeType(3.14))
    println(describeType(true))
    val whiskers = new Cat("John") //Can't write it as whiskers = Cat("John") as its not a case class so its companion object doesn't have an apply method
    println(describeType(whiskers))

    println("\n--- List Pattern Matching ---")
    println(describeList(List()))
    println(describeList(List(5)))
    println(describeList(List(1, 2, 3, 4)))
  }

}
