import java.util.*;

public class Main {
    static Database db = new Database();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("MiniRDBMS started (type exit to quit)");

        while (true) {
            System.out.print("> ");
            String sql = sc.nextLine();
            if (sql.equalsIgnoreCase("exit")) break;

            try {
                handle(sql);
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    static void handle(String sql) {
        if (sql.startsWith("CREATE TABLE")) {
            String table = sql.split(" ")[2];
            String body = sql.substring(sql.indexOf("(") + 1, sql.lastIndexOf(")"));
            String[] defs = body.split(",");

            List<Column> cols = new ArrayList<>();
            for (String d : defs) {
                String[] p = d.trim().split(" ");
                cols.add(new Column(
                        p[0],
                        DataType.valueOf(p[1]),
                        d.contains("PRIMARY"),
                        d.contains("UNIQUE")
                ));
            }

            db.createTable(table, cols);
            System.out.println("OK");
        }

        else if (sql.startsWith("INSERT INTO")) {
            String table = sql.split(" ")[2];
            String body = sql.substring(sql.indexOf("(") + 1, sql.lastIndexOf(")"));
            List<Object> vals = new ArrayList<>();
            for (String v : body.split(",")) {
                vals.add(v.trim().replace("'", ""));
            }
            db.getTable(table).insert(vals);
            System.out.println("1 row inserted");
        }

        else if (sql.startsWith("SELECT")) {
            String table = sql.split("FROM")[1].trim();
            for (List<Object> r : db.getTable(table).rows) {
                System.out.println(r);
            }
        }
    }
}
