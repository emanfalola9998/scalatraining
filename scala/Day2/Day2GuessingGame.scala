package Day2

import scala.util.Random

object Day2GuessingGame extends App {

  val randomNumber = Random.nextInt(100) + 1  // 1–100

  def guessingGameMethod(count: Int): Unit = {
    val input = scala.io.StdIn.readLine("Guess the number: ").toInt

    if (input < randomNumber) {
      val nextCount = count + 1
      println("Guess Higher")
      println(s"You have guessed $nextCount times")
      guessingGameMethod(nextCount)
    }
    else if (input > randomNumber) {
      val nextCount = count + 1
      println("Guess Lower")
      println(s"You have guessed $nextCount times")
      guessingGameMethod(nextCount)
    }
    else {
      println(s"Well done you guessed correctly in $count guesses")
    }

  }

  guessingGameMethod(0) // calling the method
}
