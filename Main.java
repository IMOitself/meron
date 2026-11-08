import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
  public static void main(String[] args) {
    if (!SQL.connect()) {
      System.out.println("cant connect to database ;-;");
      return;
    }
    SQL.run("INSERT INTO categories(name) VALUES ('lunch')");
  }

  public class SQL {

    static Connection conn;

    static boolean connect() {
      try {
        System.out.println("connecting to database...");
        conn = DriverManager.getConnection("jdbc:sqlite:meron.db");
        System.out.println("connected.");

      } catch (Exception e) {
        System.out.println("error: " + e.getMessage());
        return false;
      }
      return true;
    }

    static void run(String query) {
      try {
        Statement stmt = conn.createStatement();
        stmt.execute(query);
        stmt.close();
      } catch (Exception e) {
        System.out.println("error: " + e.getMessage());
      }
    }
  }
}