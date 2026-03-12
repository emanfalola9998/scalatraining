package Day3

object SetsAndMapsDay3 {

  def main(args: Array[String]): Unit = {
    println("--- Sets (unique elements) ---")
    val set1 = Set(1, 2, 3, 4, 5)
    val set2 = Set(4, 5, 6, 7, 8)

    println(s"Set1: $set1")
    println(s"Contains 4?: ${set1.contains(4)}")
    println(s"Contains 10?: ${set1.contains(10)}")


    // Set operations
    println(s"Union: ${set1 ++ set2}")
    println(s"Intersection: ${set1.intersect(set2)}")
    println(s"Difference (set1 - set2): ${set1.diff(set2)}")

    // Add/remove elements
    val newSet = set1 + 6 - 1
    println(s"Add 6, remove 1: $newSet")

    println("\n--- Maps (key-value pairs) ---")
    val ages = Map("Alice" -> 25, "Bob" -> 30, "Charlie" -> 35)

    println(s"Ages: $ages")
    println(s"Alice's age: ${ages.get("Alice")}")

    // Safe access with get (returns Option)
    println(s"Dave's age: ${ages.get("Dave")}")
    println(s"Dave's age or default: ${ages.getOrElse("Dave", 0)}")

    // Add/update entries
    val updated = ages + ("Dave" -> 28) + ("Alice" -> 26)
    println(s"Updated map: $updated")

    // remove entry
    val removed = ages - "Bob"
    println(s"Removed Bob: $removed")

    println("\n --- Map Operations ---")
    println(s"Keys: ${ages.keys}")
    println(s"Values: ${ages.values}")
    println(s"Contains Alice? ${ages.contains("Alice")}")

    // Transform map values,
    // Pattern matching occurring here, as we map over we map over each entry, as each entry essentially a tuple we can pattern match the tuple and deconstruct it and manipulate the data
    val agesInMonths = ages.map { case (name, age) => (name, age * 12) }
    println(s"Ages in months: $agesInMonths")

    // Filter map
    // Scala implicitly generates the match for you. As pattern matching inside function parameters is sugar
    val over30 = ages.map { case (name, age) => age > 30 }
    println(s"People over 30: $over30")
  }

}
