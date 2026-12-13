package src;


public class Main {

    public static void main(String[] args) {

        QuoteManager manager = new QuoteManager();

        Quote today = manager.getTodayQuote();

        System.out.println("========== WorldLight ==========");
        System.out.println("오늘의 명언");
        System.out.println();

        System.out.print("\"" + today.getContent() + "\"");
        System.out.println("- " + today.getAuthor());

        System.out.println();
        System.out.println("카테고리: " + today.getCategory());
        System.out.println();

        System.out.println("================================");
    }
}
