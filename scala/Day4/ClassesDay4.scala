object ClassesDay4 {

  // Basic class definition
  class Person(val name: String, val age: Int) {
    // This is a method
    def greet(): String = {
      s"Hello, my name is $name and I'm $age years old"
    }

    // Method with parameters
    def isOlderThan(other: Person): Boolean = {
      this.age > other.age
    }
  }

  // Class with private fields
  class BankAccount(private var balance: Double) {

    // Public method to read private field
    def currentBalance: Double = balance

    // Method that modifies private field
    def deposit(amount: Double): Unit = {
      require(amount > 0, "Deposit amount must be positive")
      balance += amount
      println(s"Deposited $amount. New balance: $balance")
    }

    def withdraw(amount: Double): Boolean = {
      if (amount > 0 && amount <= balance) {
        balance -= amount
        println(s"Withdrew $amount. New balance: $balance")
        true
      } else {
        println(s"Insufficient funds or invalid amount")
        false
      }
    }
  }

  // Class with auxiliary constructor
  class Book(val title: String, val author: String, val year: Int) {
    // Auxiliary constructor with fewer parameters
    def this(title: String, author: String) = {
      this(title, author, 2024)  // Must call primary constructor
    }

    override def toString: String = {
      s"$title by $author ($year)"
    }
  }

  def main(args: Array[String]): Unit = {
    println("--- Basic Class Usage ---")
    val alice = new Person("Alice", 25)
    val bob = new Person("Bob", 30)

    println(alice.greet())
    println(bob.greet())
    println(s"Is Bob older than Alice? ${bob.isOlderThan(alice)}")

    println("\n--- Bank Account ---")
    val account = new BankAccount(1000.0)
    println(s"Initial balance: ${account.currentBalance}")
    account.deposit(500.0)
    account.withdraw(200.0)
    account.withdraw(2000.0)  // Should fail

    println("\n--- Books ---")
    val book1 = new Book("1984", "George Orwell", 1949)
    val book2 = new Book("Scala for Beginners", "John Doe")  // Uses default year
    println(book1)
    println(book2)
  }
}