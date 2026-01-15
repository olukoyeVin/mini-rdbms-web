import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.*;

public class WebApp {

    static Database db = new Database();

    public static void main(String[] args) throws Exception {

        db.createTable("users", List.of(
                new Column("id", DataType.INT, true, true),
                new Column("name", DataType.VARCHAR, false, false)
        ));

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/users", exchange -> {
            respond(exchange, db.getTable("users").rows.toString());
        });

        server.createContext("/users/create", exchange -> {
            Map<String, String> params = queryParams(exchange);
            db.getTable("users").insert(List.of(
                    params.get("id"),
                    params.get("name")
            ));
            respond(exchange, "User created");
        });

        server.createContext("/users/delete", exchange -> {
            Map<String, String> params = queryParams(exchange);
            db.getTable("users").deleteWhere("id", params.get("id"));
            respond(exchange, "User deleted");
        });

        server.start();
        System.out.println("Server started at http://localhost:8080");
    }

    static void respond(HttpExchange ex, String body) {
        try {
            ex.sendResponseHeaders(200, body.getBytes().length);
            OutputStream os = ex.getResponseBody();
            os.write(body.getBytes());
            os.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static Map<String, String> queryParams(HttpExchange ex) {
        Map<String, String> map = new HashMap<>();
        String q = ex.getRequestURI().getQuery();
        if (q == null) return map;

        for (String pair : q.split("&")) {
            String[] kv = pair.split("=");
            map.put(kv[0], kv[1]);
        }
        return map;
    }
}
