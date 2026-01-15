import java.util.*;

public class Table {
    String name;
    List<Column> columns;
    List<List<Object>> rows = new ArrayList<>();
    Map<String, Map<Object, Integer>> indexes = new HashMap<>();

    public Table(String name, List<Column> columns) {
        this.name = name;
        this.columns = columns;
        for (Column c : columns) {
            if (c.primaryKey || c.unique) {
                indexes.put(c.name, new HashMap<>());
            }
        }
    }

    public void insert(List<Object> values) {
        for (int i = 0; i < columns.size(); i++) {
            Column c = columns.get(i);
            if (indexes.containsKey(c.name)) {
                if (indexes.get(c.name).containsKey(values.get(i))) {
                    throw new RuntimeException("Constraint violation on " + c.name);
                }
            }
        }

        rows.add(values);
        int idx = rows.size() - 1;

        for (int i = 0; i < columns.size(); i++) {
            Column c = columns.get(i);
            if (indexes.containsKey(c.name)) {
                indexes.get(c.name).put(values.get(i), idx);
            }
        }
    }
    public void deleteWhere(String column, Object value) {
        int colIndex = -1;
        for (int i = 0; i < columns.size(); i++) {
            if (columns.get(i).name.equals(column)) {
                colIndex = i;
                break;
            }
        }

        if (colIndex == -1) return;

        Iterator<List<Object>> it = rows.iterator();
        while (it.hasNext()) {
            List<Object> row = it.next();
            if (row.get(colIndex).equals(value)) {
                it.remove();
            }
        }

        // rebuild indexes
        indexes.values().forEach(Map::clear);
        for (int i = 0; i < rows.size(); i++) {
            List<Object> r = rows.get(i);
            for (int j = 0; j < columns.size(); j++) {
                Column c = columns.get(j);
                if (indexes.containsKey(c.name)) {
                    indexes.get(c.name).put(r.get(j), i);
                }
            }
        }
    }



}
