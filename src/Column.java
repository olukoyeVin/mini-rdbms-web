public class Column {
    String name;
    DataType type;
    boolean primaryKey;
    boolean unique;

    public Column(String name, DataType type, boolean primaryKey, boolean unique) {
        this.name = name;
        this.type = type;
        this.primaryKey = primaryKey;
        this.unique = unique;
    }
}
