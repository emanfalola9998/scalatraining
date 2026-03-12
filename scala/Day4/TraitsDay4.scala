package Day4


object TraitsDay4 {

  // Trait - like an interface, but can have implementation
  trait Animal {
    def name: String  // Abstract - must be implemented

    def speak(): String  // Abstract method

    def eat(food: String): Unit = {  // Concrete method
      println(s"$name is eating $food")
    }
  }

  // Class implementing a trait
  class Dog(val name: String) extends Animal {
    def speak(): String = "Woof!"
  }

  class Cat(val name: String) extends Animal {
    def speak(): String = "Meow!"

    // Override the concrete method
    override def eat(food: String): Unit = {
      println(s"$name sniffs $food suspiciously, then eats it")
    }
  }

  // Multiple traits - trait composition
  trait Swimmer {
    def swim(): String = "Swimming!"
  }

  trait Flyer {
    def fly(): String = "Flying!"
  }

  // Mix in multiple traits with "with"
  class Duck(val name: String) extends Animal with Swimmer with Flyer {
    def speak(): String = "Quack!"
  }

  // Traits with abstract fields
  trait Vehicle {
    def wheels: Int  // Abstract field
    def maxSpeed: Int

    def describe(): String = {
      s"This vehicle has $wheels wheels and max speed $maxSpeed km/h"
    }
  }

  class Car(val wheels: Int, val maxSpeed: Int) extends Vehicle
  class Bicycle(val maxSpeed: Int) extends Vehicle {
    val wheels: Int = 2  // Concrete implementation
  }

  // Practical example: Ordered trait
  trait Comparable[T] {
    def compare(other: T): Int  // < 0 if less, 0 if equal, > 0 if greater

    def <(other: T): Boolean = compare(other) < 0
    def >(other: T): Boolean = compare(other) > 0
    def ===(other: T): Boolean = compare(other) == 0  }

  class Student(val name: String, val grade: Int) extends Comparable[Student] {
    def compare(other: Student): Int = this.grade - other.grade

    override def toString: String = s"$name (grade: $grade)"
  }

  def main(args: Array[String]): Unit = {
    println("--- Animals ---")
    val dog = new Dog("Buddy")
    val cat = new Cat("Whiskers")

    println(s"${dog.name} says: ${dog.speak()}")
    dog.eat("bone")

    println(s"${cat.name} says: ${cat.speak()}")
    cat.eat("fish")

    println("\n--- Duck with multiple traits ---")
    val duck = new Duck("Donald")
    println(s"${duck.name} says: ${duck.speak()}")
    println(s"${duck.name} can: ${duck.swim()}")
    println(s"${duck.name} can: ${duck.fly()}")
    duck.eat("bread")

    println("\n--- Vehicles ---")
    val car = new Car(4, 200)
    val bike = new Bicycle(30)

    println(car.describe())
    println(bike.describe())

    println("\n--- Comparable Students ---")
    val alice = new Student("Alice", 85)
    val bob = new Student("Bob", 92)
    val charlie = new Student("Charlie", 78)

    println(s"Is Bob better than Alice? ${bob > alice}")
    println(s"Is Charlie better than Alice? ${charlie > alice}")
    println(s"Are they equal? ${alice == bob}")
  }
}