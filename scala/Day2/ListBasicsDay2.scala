package Day2

object ListBasicsDay2 {

  def main(args: Array[String]): Unit = {
    // Creating lists
    val numbers = List(1, 2, 3, 4, 5)
    val names = List("Alice", "Bob", "Charlie")
    val empty = List()

    println(s"Numbers: $numbers")
    println(s"First number: ${numbers.head}") // 1
    println(s"Rest of numbers: ${numbers.tail}") // List(2,3,4,5)
    println(s"Is empty? ${numbers.isEmpty}") // false

    // Common operations
    println("\n--- Map (transform each element) ---")
    val doubled = numbers.map(n => n * 2)
    println(s"Doubled: $doubled") // List(2,4,6,8,10)

    val uppercased = names.map(name => name.toUpperCase)
    println(s"Uppercased: $uppercased") // List(ALICE, BOB, CHARLIE)

    println("\n--- Filter (keep elements matching condition) ---")
    val evenNumbers = numbers.filter(n => n % 2 == 0)
    println(s"Even numbers: $evenNumbers") // List(2,4)

    val longNames = names.filter(name => name.length > 4)
    println(s"Names longer than 4 chars: $longNames") // List("Alice", "Charlie")

    println("\n--- Reduce/Fold (combine elements) ---")
    val sum = numbers.reduce((a, b) => a + b)
    // Or shorter: numbers.sum
    println(s"Sum of numbers: $sum") // 15

    val product = numbers.reduce((a, b) => a * b)
    println(s"Product of numbers: $product") // 120

    println("\n--- Chaining operations ---")
    val result = numbers
      .filter(n => n % 2 == 0)  // Keep even numbers
      .map(n => n * 3)           // Triple them
      .sum                       // Sum them up

    println(s"Even numbers, tripled, summed: $result") // 18
    
    
    
  }
}