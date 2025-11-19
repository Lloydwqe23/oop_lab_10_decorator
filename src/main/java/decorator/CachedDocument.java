package decorator;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CachedDocument extends AbstractDecorator {

    private final Connection conn;

    public CachedDocument(Document document) {
        super(document);
        try {
            conn = DriverManager.getConnection("jdbc:sqlite::memory:");
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE IF NOT EXISTS cache (id TEXT PRIMARY KEY, text TEXT)");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String parse() {
        String key = document.getId();

        try (PreparedStatement ps = conn.prepareStatement("SELECT text FROM cache WHERE id = ?")) {
            ps.setString(1, key);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("text");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        String text = super.parse();

        try (PreparedStatement ps = conn.prepareStatement("INSERT INTO cache (id, text) VALUES (?, ?)")) {
            ps.setString(1, key);
            ps.setString(2, text);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return text;
    }
}
