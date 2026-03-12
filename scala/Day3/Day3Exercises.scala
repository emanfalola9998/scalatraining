package Day3

object Day3Exercises {

  def dayOfWeek(day: Int): String = day match {
    // YOUR CODE HERE
    case 1 => "Monday"
    case 2 => "Tuesday"
    case 3 => "Wednesday"
    case 4 => "Thursday"
    case 5 => "Friday"
    case 6 => "Saturday"
    case 7 => "Sunday"
  }

  def fizzBuzz(n: Int): String = n match {
    // YOUR CODE HERE (hint: use guards)
    case a if n % 15 == 0  => "FizzBuzz"
    case b if n % 3 == 0 => "Fizz"
    case c if n % 5 == 0 => "Buzz"
    case _ => n.toString
  }

  def listSum(list: List[Int]): Int = list match {
    // YOUR CODE HERE
    // Hint: Nil case returns 0, head :: tail case returns head + listSum(tail)
    case Nil => 0
    case head :: Nil =>  head
    case head :: tail => head + listSum(tail) // recursion: calling the method within itself
  }

  def longestWord(words: List[String]): String = {
    // YOUR CODE HERE
//    words.maxBy(x => x.length)
    words.maxBy(_.length) // // maxBy applies _.length to each word and finds the max
  }

  def wordFrequency(words: List[String]): Map[String, Int] = {
    words.groupBy(identity).map { // identity means "group by the word itself" could've been groupBy(_.toUpperCase) would group by uppercase version
      case (word, list) => (word, list.length) // used case as Maps when iterated over produce tuples deconstructing with case makes it easier to manipulate
    }
  }


  def analyzeGrades(grades: Map[String, Int]): (List[String], Double) = {
    val passed = grades.filter(_._2 >= 60).keys.toList
    val averageScore = grades.values.sum.toDouble / grades.values.size
    (passed, averageScore)
  }

}
