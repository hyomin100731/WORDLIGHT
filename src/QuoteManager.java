
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

public class QuoteManager {

    private QuoteStorage storage = new QuoteStorage();
    private Random random = new Random();

    private LocalDate cachedDate;
    private Quote cachedQuote;


    public Quote getTodayQuote() {

        LocalDate today = LocalDate.now();

    
        if (today.equals(cachedDate) && cachedQuote != null) {
            return cachedQuote;
        }

        try {
            String[] savedData = storage.load();

            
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


    private Quote getRandomQuote() {

        ArrayList<Quote> quotes = QuoteData.getAllQuotes();

        int index = random.nextInt(quotes.size());

        return quotes.get(index);
    }
}
