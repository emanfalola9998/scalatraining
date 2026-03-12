package Day4

object CaseClassesDay4 {

  // Case class - automatic features!
  case class Person(name: String, age: Int)

  // Case class with methods
  case class Point(x: Double, y: Double) {
    def distanceFrom(other: Point): Double = {
      math.sqrt(math.pow(other.x - x, 2) + math.pow(other.y - y, 2))
    }

    def +(other: Point): Point = Point(x + other.x, y + other.y)
  }

  // Case classes are great for modeling data
  case class Book(title: String, author: String, year: Int, isbn: String)

  case class Address(street: String, city: String, country: String)
  case class Employee(name: String, age: Int, address: Address, salary: Double)

  def main(args: Array[String]): Unit = {
    println("--- Case Class Features ---")

    // 1. No "new" keyword needed
    val alice = Person("Alice", 25)
    val bob = Person("Bob", 30)

    // 2. Automatic toString
    println(alice)  // Person(Alice,25)

    // 3. Automatic equals and hashCode
    val alice2 = Person("Alice", 25)
    println(s"alice == alice2? ${alice == alice2}")  // true!

    val charlie = Person("Charlie", 25)
    println(s"alice == charlie? ${alice == charlie}")  // false

    // 4. Access fields directly (they're val by default)
    println(s"Alice's name: ${alice.name}")
    println(s"Alice's age: ${alice.age}")

    // 5. Copy method - create modified copies
    val olderAlice = alice.copy(age = 26)
    println(s"Original: $alice")
    println(s"Older: $olderAlice")

    val renamedAlice = alice.copy(name = "Alicia")
    println(s"Renamed: $renamedAlice")

    println("\n--- Point Example ---")
    val p1 = Point(0, 0)
    val p2 = Point(3, 4)

    println(s"Distance from $p1 to $p2: ${p1.distanceFrom(p2)}")

    val p3 = p1 + p2
    println(s"$p1 + $p2 = $p3")

    println("\n--- Nested Case Classes ---")
    val address = Address("123 Main St", "New York", "USA")
    val employee = Employee("John Doe", 35, address, 75000.0)

    println(employee)

    // Copy with nested modification
    val relocated = employee.copy(
      address = employee.address.copy(city = "San Francisco")
    )
    println(s"Original: ${employee.address.city}")
    println(s"Relocated: ${relocated.address.city}")

    println("\n--- Pattern Matching with Case Classes ---")
    def describePerson(person: Person): String = person match {
      case Person("Alice", _) => "It's Alice!"
      case Person(name, age) if age < 18 => s"$name is a minor"
      case Person(name, age) if age >= 65 => s"$name is a senior"
      case Person(name, age) => s"$name is $age years old"
    }

    println(describePerson(alice))
    println(describePerson(Person("Bob", 15)))
    println(describePerson(Person("Charlie", 70)))
  }
}
