package src;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class QuoteStorage {

    private final Path filePath = Path.of("today_quote.txt");

    // 저장된 오늘의 명언 불러오기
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

    // 오늘의 날짜와 명언 ID 저장하기
    public void save(String date, String quoteId) throws IOException {

        String data = date + "\n" + quoteId;

        Files.writeString(filePath, data, StandardCharsets.UTF_8);
    }
}
