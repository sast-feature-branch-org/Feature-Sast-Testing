using System.Data.SqlClient;

public class Users {
    public void Find(SqlConnection connection, string name) {
        SqlCommand command = new SqlCommand("SELECT * FROM users WHERE name = '" + name + "'", connection);
        command.ExecuteReader();
    }
}
