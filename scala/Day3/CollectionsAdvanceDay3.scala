package Day3

object CollectionsAdvanceDay3 {
  def main(args: Array[String]): Unit = {
    val numbers = List(1,2,3,4,5,6,7,8,9,10)
    val words = List("apple", "banana", "cherry", "date", "elderberry")

    println("----FlatMap (map + flatten) ----")
    // flatmap flattens nested lists
    val pairs = List(1,2,3).flatMap(n => List(n,n*10))
    println(s"Pairs: $pairs")

    // Practical use: generate combinations
    // You want each number paired with each word.
    val combinations = numbers.flatMap(x => words.map(w => (x, w)))
    // for comprehension: easier to read
    val combinationsForComprehension = for {
      x <- numbers
      w <- words
    } yield (x, w)

    println(combinations)


    println("\n--- Find and Exists ---")
    val firstEven = numbers.find(n => n%2 == 0) // Option[Int]
    println(s"Print first even number: ${firstEven} or return None") // You can chain the .get() method to pull out the value outside of the Some()

    val hasLargeNumbers = numbers.exists(n => n > 50) // Boolean
    println(s"Has large number $hasLargeNumbers or false")

    val allPositive = numbers.forall(n => n > 0) // Boolean
    println(s"They are all Positive yes, $allPositive")

    println("\n ---GroupBy ----")
    val grouped = numbers.groupBy(n => n % 2 == 0)
    println(s"Grouped by even/old: $grouped")

    val wordsByLength = words.groupBy(_.length)
    println(s"Words grouped by length $wordsByLength")

    println("\n--- Partition ---")
    val (evens, odds) = numbers.partition(n => n % 2 == 0)
    println(s"Evens: $evens")
    println(s"Odds: $odds")

    println("\n--- Zip ---")
    val zipped = List(1,2,3).zip(List("a", "b", "c"))
    println(s"Zipped: $zipped") // List (1,a), (2,b), (3,c))

    println("\n ---Take, Drop, Slice ---")
    println(s"Take 3: ${numbers.take(3)})")
    println(s"Drop 3: ${numbers.drop(3)}")
    println(s"Slice 2 to 5: ${numbers.slice(2,5)}")

    println("\n--- Sorting ---")
    val unsorted = List(5,2,8,1,9)
    println(s"Sorted ascending: ${unsorted.sorted}")
    println(s"Sorted descending: ${unsorted.sortBy(n => -n)}")

    println(s"Words sorted by length: ${words.sortBy(_.length)}")

    println("\n--- Distinct and Contains ---")
    val duplicates = List(1,2,3,4,5,6,7,8,9)
    println(s"Distinct: ${duplicates.distinct}")
    println(s"Contains: ${duplicates.contains(3)}")

  }

}
