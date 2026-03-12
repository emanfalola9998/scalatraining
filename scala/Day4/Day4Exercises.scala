package Day4

object Day4Exercises {

  // Exercise 1: Create a Rectangle class
  // - Should have width and height (immutable)
  // - Calculate area
  // - Calculate perimeter
  // - Method to check if it's a square
  class Rectangle(val width: Double, val height: Double) {

    def area(): Double = {
      width * height
    }

    def perimeter(): Double = {
      2 * width + 2 * height
    }

    def isSquare(): Boolean = {
      width == height
    }
  }

  // Exercise 2: Create a Temperature class with companion object
  // - Store temperature in Celsius
  // - Method to convert to Fahrenheit
  // - Method to convert to Kelvin
  // - Companion object with factory methods:
  //   - fromFahrenheit
  //   - fromKelvin
  class Temperature private(val celsius: Double) {
    // YOUR CODE HERE

    def Fahrenheit(): Double = {
      (celsius * 9/5) + 32
    }

    def kelvin(): Double = {
      celsius + 273.15
    }
  }

  object Temperature {
    // YOUR CODE HERE
    def fromFahrenheit(f: Double): Temperature = {
      new Temperature((f-32) * 5/9)
    }

    def fromKelvin(k: Double): Temperature = {
      new Temperature(k - 273.15)
    }
  }

  // Exercise 3: Create traits for a simple game
  // Trait Movable with method move()
  // Trait Drawable with method draw()
  // Create a Player class that mixes both traits
  trait Movable {
    // YOUR CODE HERE
    def move(): Int = 10
  }

  trait Drawable {
    // YOUR CODE HERE
    def draw(): Int
  }

  class Player(val name: String, var x: Int, var y: Int) extends Movable with Drawable {
    // YOUR CODE HERE
    override def move(): Int = {
      x + 10
    }

    def draw(): Int = {
      y + 10
    }
  }

  // Exercise 4: Create case classes for a simple blog system
  // - User (id, username, email)
  // - Post (id, title, content, author: User, likes: Int)
  // - Comment (id, content, author: User, post: Post)
  // Add methods:
  // - Post: addLike() returns new Post with likes + 1
  // - Post: isPopular() returns true if likes > 100
  case class User(id: Int, username: String, email: String) {

  }

  case class Post(id: Int, title: String, content: String, author: User, likes: Int) {

    def addLike(): Post = {
      // We needed to return a new post but the class hasn't been instantiated so to be able to access it when needed we reference "this" keyword
      this.copy(likes = likes + 1)
    }

    def isPopular(): Boolean = {
      likes > 100 // no if statement needed this will return a boolean already
    }

  }

  case class Comment(id: String, contet:String, author: User, post:Post) {

  }

  // Exercise 5: Shape hierarchy
  // Create a sealed trait Shape
  // Create case classes: Circle, Rectangle, Triangle
  // Function to calculate area for any shape using pattern matching
  sealed trait Shape

  case class Circle(radius:Double) extends Shape
  case class Rectangles(length:Double, width: Double) extends Shape
  case class Triangle(base: Double, height: Double) extends Shape

  def calculateArea(shape: Shape): Double = shape match {
    // YOUR CODE HERE
    case Circle(radius) => math.Pi * radius * radius
    case Rectangles(length, width) => length * width
    case Triangle(base, height) => (base * height) * 0.5
  }

  def main(args: Array[String]): Unit = {
    println("--- Exercise 1: Rectangle ---")
    val rect = new Rectangle(5.0, 3.0)
    println("area: " + rect.area())
    println("isSquare: " + rect.isSquare())


    println("\n--- Exercise 2: Temperature ---")
    val temp = Temperature.fromFahrenheit(98.6)
    println("kelvin: " + temp.kelvin())

    println("\n--- Exercise 3: Player ---")
    val player = new Player("Hero", 0, 0)
    println("draw: " + player.draw())

    println("\n--- Exercise 4: Blog System ---")
    val user = User(1, "alice", "alice@example.com")
    val post = Post(1, "Hello World", "My first post", user, 50)
    println("addLike: " + post.addLike())

    println("\n--- Exercise 5: Shapes ---")
    val circle = Circle(5.0)
    val rectangle = Rectangles(4.0, 6.0)
    val triangle = Triangle(3.0, 4.0)
    println("triangle: " + calculateArea(triangle))
  }
}