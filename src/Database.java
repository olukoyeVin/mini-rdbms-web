import java.util.*;

public class Database {
    Map<String, Table> tables = new HashMap<>();

    public void createTable(String name, List<Column> columns) {
        tables.put(name, new Table(name, columns));
    }

    public Table getTable(String name) {
        return tables.get(name);
    }
}
