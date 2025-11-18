import java.sql.Connection;
import java.sql.DriverManager;
import java.util.UUID;

public class MotherDuckTest {
    public static void main(String[] args) throws Exception {
        String token = "xxxx";
        String db = "my_db";

        for (int i = 0; i < 20; i++) {
            String id = UUID.randomUUID().toString();
            String url = String.format(
                "jdbc:duckdb:md:%s?motherduck_token=%s&session_hint=session-%s-%s",
                db, token, id, i
            );

            long startTime = System.currentTimeMillis();

            try {
                Connection connection = DriverManager.getConnection(url);
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

            long endTime = System.currentTimeMillis();
            System.out.println("Iteration " + i + " took " + (endTime - startTime) + " ms");
        }
    }
}
