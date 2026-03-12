package Day5

object OptionChaining {

  case class Address(street: String, city: String, zipCode: Option[String])
  case class User(name: String, email: String, address: Option[Address])

  // Database simulation
  val users = Map(
    1 -> User("Alice", "alice@example.com", Some(Address("123 Main St", "NYC", Some("10001")))),
    2 -> User("Bob", "bob@example.com", Some(Address("456 Oak Ave", "LA", None))),
    3 -> User("Charlie", "charlie@example.com", None)
  )

  def findUser(id: Int): Option[User] = users.get(id)

  def main(args: Array[String]): Unit = {
    println("--- Nested Options ---")

    // Getting nested optional values
    val user1 = findUser(1)


    // The ugly way - nested pattern matching
    val zipCode1 = user1 match {
      case Some(u) => u.address match {
        case Some(addr) => addr.zipCode match {
          case Some(zip) => zip
          case None => "No zip code"
        }
        case None => "No address"
      }
      case None => "User not found"
    }
    println(s"Zip code (ugly way): $zipCode1")

    // The Scala way - flatMap!
    val zipCode2 = findUser(1)
      .flatMap(u => u.address)
      .flatMap(addr => addr.zipCode)
      .getOrElse("Not found")
    println(s"Zip code (clean way): $zipCode2")

    // For-comprehension (even cleaner!)
    val zipCode3 = for {
      user <- findUser(1)
      address <- user.address
      zip <- address.zipCode
    } yield zip
    println(s"Zip code (for-comprehension): ${zipCode3.getOrElse("Not found")}")

    println("\n--- Map vs FlatMap ---")

    // map returns Option[Option[Address]]
    val addressMap: Option[Option[Address]] = findUser(1).map(_.address)
    println(s"With map: $addressMap")  // Some(Some(Address(...)))

    // flatMap returns Option[Address]
    val addressFlatMap: Option[Address] = findUser(1).flatMap(_.address)
    println(s"With flatMap: $addressFlatMap")  // Some(Address(...))

    println("\n--- Practical Examples ---")

    // Get city for user 1
    val city1 = findUser(1).flatMap(_.address).map(_.city)
    println(s"City for user 1: ${city1.getOrElse("Unknown")}")

    // Get city for user 3 (no address)
    val city3 = findUser(3).flatMap(_.address).map(_.city)
    println(s"City for user 3: ${city3.getOrElse("Unknown")}")

    // Get email length for user 2
    val emailLength = findUser(2).map(_.email.length)
    println(s"Email length for user 2: ${emailLength.getOrElse(0)}")
  }
}