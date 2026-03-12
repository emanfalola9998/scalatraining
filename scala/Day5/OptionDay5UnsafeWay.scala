package Day5

object OptionDay5UnsafeWay {

  // The old way (Java style) - BAD!
  def findUserByIdUnsafe(id: Int): String = {
    val users = Map(1 -> "Alice", 2 -> "Bob", 3 -> "Charlie")
    if (users.contains(id)) {
      users(id)
    } else {
      null  // 💀 Danger! NullPointerException waiting to happen
    }
  }

  def oldWayDemo(): Unit = {
    println("--- The Unsafe Way (DON'T DO THIS) ---")
    val user = findUserByIdUnsafe(1)
    println(s"User: $user")

    val noUser = findUserByIdUnsafe(999)
    // This will crash if we try to use noUser without checking!
    // println(s"Length: ${noUser.length}")  // 💥 NullPointerException!

    // We have to remember to check for null
    if (noUser != null) {
      println(s"User: $noUser")
    } else {
      println("User not found")
    }
  }

}
