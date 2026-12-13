package src;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

public class QuoteManager {

    private QuoteStorage storage = new QuoteStorage();
    private Random random = new Random();

    private LocalDate cachedDate;
    private Quote cachedQuote;

    // 오늘의 명언 가져오기
    public Quote getTodayQuote() {

        LocalDate today = LocalDate.now();

        // 이미 오늘의 명언을 가져왔다면 저장된 명언 반환
        if (today.equals(cachedDate) && cachedQuote != null) {
            return cachedQuote;
        }

        try {
            String[] savedData = storage.load();

            // 저장된 날짜가 오늘인지 확인
            if (savedData != null) {

                LocalDate savedDate = LocalDate.parse(savedData[0]);

                if (savedDate.equals(today)) {

                    Quote savedQuote = QuoteData.getQuoteById(savedData[1]);

                    if (savedQuote != null) {
                        cachedDate = today;
                        cachedQuote = savedQuote;

                        return cachedQuote;
                    }
                }
            }

            // 오늘의 명언이 없으면 새로운 명언 선택
            Quote newQuote = getRandomQuote();

            storage.save(today.toString(), newQuote.getId());

            cachedDate = today;
            cachedQuote = newQuote;

            return newQuote;

        } catch (IOException | RuntimeException e) {

            System.out.println("명언 저장 파일 오류: " + e.getMessage());

            Quote newQuote = getRandomQuote();

            cachedDate = today;
            cachedQuote = newQuote;

            return newQuote;
        }
    }

    // 랜덤 명언 선택
    private Quote getRandomQuote() {

        ArrayList<Quote> quotes = QuoteData.getAllQuotes();

        int index = random.nextInt(quotes.size());

        return quotes.get(index);
    }
}
