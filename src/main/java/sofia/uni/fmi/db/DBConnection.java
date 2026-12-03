package sofia.uni.fmi.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import io.github.cdimascio.dotenv.Dotenv;
import sofia.uni.fmi.exceptions.DBException;

public class DBConnection {
    private static final Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
    public static Connection connect() {
        try {
            return DriverManager.getConnection(
                    dotenv.get("DB_URL"),
                    dotenv.get("DB_USER"),
                    dotenv.get("DB_PASSWORD")
            );
        } catch (SQLException e) {
            throw new DBException("Handle DB connection problem", e);
        }
    }

    public static void main(String... args) {
       try {
           connect();
           System.out.println("correct");
       } catch (Exception e) {
           System.out.println("incorrect" + e);
       }
    }
}
