
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.stage.Stage;

public class GUI {

    public static void main(String[] args) {
        Platform.startup(() -> {
            showWindow();
        });
    }

    public static void showWindow() {
        QuoteManager manager = new QuoteManager();
        Quote today = manager.getTodayQuote();

        Stage stage = new Stage();

        Label logo = new Label("WorldLight");
        logo.setStyle(
            "-fx-font-size: 32px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #222222;"
        );

        Label title = new Label("오늘의 명언");
        title.setStyle(
            "-fx-font-size: 18px;" +
            "-fx-text-fill: #888888;"
        );

        Label content = new Label("\"" + today.getContent() + "\"");
        content.setWrapText(true);
        content.setMaxWidth(500);
        content.setAlignment(Pos.CENTER);
        content.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #333333;"
        );

        Label author = new Label("- " + today.getAuthor());
        author.setStyle(
            "-fx-font-size: 16px;" +
            "-fx-text-fill: #777777;"
        );

        Label category = new Label(today.getCategory());
        category.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-text-fill: #999999;"
        );

        VBox card = new VBox(25);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(50));
        card.setMaxWidth(620);
        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 20;" +
            "-fx-border-color: #eeeeee;" +
            "-fx-border-radius: 20;"
        );

        card.getChildren().addAll(content, author, category);

        Label footer = new Label("A little wisdom every day.");
        footer.setStyle(
            "-fx-font-size: 12px;" +
            "-fx-text-fill: #aaaaaa;"
        );

        VBox root = new VBox(35);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #f4f5f7;");
        root.getChildren().addAll(logo, title, card, footer);

        Scene scene = new Scene(root, 850, 600);

        stage.setTitle("WorldLight");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
