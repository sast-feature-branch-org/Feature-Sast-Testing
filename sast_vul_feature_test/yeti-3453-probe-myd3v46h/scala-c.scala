import java.sql.Connection

class Users {
  def find(connection: Connection, name: String) = {
    val statement = connection.createStatement()
    statement.executeQuery("SELECT * FROM users WHERE name = '" + name + "'")
  }
}
