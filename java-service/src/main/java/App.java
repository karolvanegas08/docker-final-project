import static spark.Spark.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {

    public static void main(String[] args) {

        port(8080);

        get("/students", (req, res) -> {

            res.type("application/json");

            StringBuilder json = new StringBuilder();

            json.append("{\"students\":[");

            try {

                String host = System.getenv("DB_HOST");
                String database = System.getenv("DB_NAME");
                String user = System.getenv("DB_USER");
                String password = System.getenv("DB_PASSWORD");

                String url = "jdbc:mysql://" + host + ":3306/" + database;

                Connection connection = DriverManager.getConnection(
                        url,
                        user,
                        password
                );

                Statement statement = connection.createStatement();

                ResultSet result = statement.executeQuery(
                        "SELECT * FROM students"
                );

                boolean first = true;

                while(result.next()) {

                    if(!first) {
                        json.append(",");
                    }

                    json.append("{");
                    json.append("\"id\":").append(result.getInt("id")).append(",");
                    json.append("\"name\":\"").append(result.getString("name")).append("\",");
                    json.append("\"email\":\"").append(result.getString("email")).append("\",");
                    json.append("\"career\":\"").append(result.getString("career")).append("\"");
                    json.append("}");

                    first = false;
                }

                json.append("]}");

                connection.close();

            } catch(Exception e) {

                e.printStackTrace();

                return """
                {
                    "error":"Database connection failed"
                }
                """;
            }

            return json.toString();
        });
    }
}