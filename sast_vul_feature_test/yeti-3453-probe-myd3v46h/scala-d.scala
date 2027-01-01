import scala.io.Source
import scala.util.Random

class Fetcher {
  def fetch(url: String): String = {
    val token = Random.nextInt(1000)
    Source.fromURL(url).mkString + token
  }

  def read(path: String): String = Source.fromFile(path).mkString
}
