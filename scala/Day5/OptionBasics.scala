package Day5

object OptionBasics {

  // The Scala way - SAFE!
  def findUserById(id: Int): Option[String] = {
    val users = Map(1 -> "Alice", 2 -> "Bob", 3 -> "Charlie")
    users.get(id)  // Returns Option[String]
  }

  def main(args: Array[String]): Unit = {
    println("--- Option Basics ---")

    // Option is either Some(value) or None
    val some: Option[String] = Some("Hello")
    val none: Option[String] = None

    println(s"some: $some")  // Some(Hello)
    println(s"none: $none")  // None

    println("\n--- Using Option ---")
    val user1 = findUserById(1)
    val user2 = findUserById(999)

    println(s"User 1: $user1")  // Some(Alice)
    println(s"User 2: $user2")  // None

    // Pattern matching on Option
    user1 match {
      case Some(name) => println(s"Found user: $name")
      case None => println("User not found")
    }

    user2 match {
      case Some(name) => println(s"Found user: $name")
      case None => println("User not found")
    }

    println("\n--- Option Methods ---")

    // 1. getOrElse - provide default value
    val name1 = user1.getOrElse("Unknown")
    val name2 = user2.getOrElse("Unknown")
    println(s"Name 1: $name1")  // Alice
    println(s"Name 2: $name2")  // Unknown

    // 2. isDefined and isEmpty
    println(s"user1 is defined: ${user1.isDefined}")  // true
    println(s"user2 is defined: ${user2.isDefined}")  // false
    println(s"user2 is empty: ${user2.isEmpty}")      // true

    // 3. map - transform the value if it exists
    val lengths = user1.map(name => name.length)
    println(s"Length of user1's name: $lengths")  // Some(5)

    val lengths2 = user2.map(name => name.length)
    println(s"Length of user2's name: $lengths2") // None

    // 4. filter - keep only if condition is true
    val shortName = user1.filter(name => name.length < 4)
    println(s"Short name: $shortName")  // None (Alice has 5 chars)

    val filtered = findUserById(2).filter(_.length < 4)  // Bob has 3 chars
    println(s"Filtered: $filtered")  // Some(Bob)

    // 5. foreach - do something if value exists
    user1.foreach(name => println(s"Hello, $name!"))
    user2.foreach(name => println(s"Hello, $name!"))  // Does nothing
  }
}