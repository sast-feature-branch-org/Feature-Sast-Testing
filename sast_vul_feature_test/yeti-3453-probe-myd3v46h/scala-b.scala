import scala.sys.process._

object Runner {
  def run(command: String): String = {
    val result = Seq("sh", "-c", command).!!
    result
  }
}
