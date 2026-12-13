package src;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class QuoteStorage {

    private final Path filePath = Path.of("today_quote.txt");

    public String[] load() throws IOException {

        if (!Files.exists(filePath)) {
            return null;
        }

        List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);

        if (lines.size() < 2) {
            return null;
        }

        return new String[]{lines.get(0), lines.get(1)};
    }
    
    public void save(String date, String quoteId) throws IOException {

        String data = date + "\n" + quoteId;

        Files.writeString(filePath, data, StandardCharsets.UTF_8);
    }
}
