package com.ltc.javafxlesson;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.layout.HBox;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

public class HelloController {
    @FXML
    private Label wordLabel;
    @FXML
    private Label statusLabel;
    @FXML
    private Label livesLabel;
    @FXML
    private TextField guessField;
    @FXML
    private Button guessButton;
    @FXML
    private Button newGameButton;
    @FXML
    private HBox lettersRow;
    @FXML
    private Canvas canvas;

    private final List<String> words = List.of(
            "KOMPÜTER", "KLAVİATURA", "SİÇAN", "PƏNCƏRƏ", "GƏZƏN",
            "DÜYMƏ", "MƏLUMAT", "SƏNƏD", "LƏVAZİMAT", "TƏDRİS",
            "PROQRAM", "LAYİHƏ", "MODUL", "SƏHNƏ", "NÜMUNƏ",
            "ŞƏKİL", "SƏS", "DƏRBƏ", "XƏRİTƏ", "USTAD"
    );

    private String secretWord;
    private Set<Character> correctGuesses;
    private Set<Character> wrongGuesses;
    private int lives;

    @FXML
    public void initialize() {
        startNewGame();
    }

    @FXML
    protected void onGuess() {
        String text = guessField.getText();
        if (text == null || text.isBlank()) {
            return;
        }
        String upper = text.substring(0, 1).toUpperCase(new java.util.Locale("az"));
        char guess = upper.charAt(0);
        guessField.clear();

        if (!Character.isLetter(guess)) {
            return;
        }

        if (correctGuesses.contains(guess) || wrongGuesses.contains(guess)) {
            statusLabel.setText("Artıq bu hərfi yoxlamısan!");
            return;
        }

        if (secretWord.indexOf(guess) >= 0) {
            correctGuesses.add(guess);
            statusLabel.setText("Düz tapdın!");
        } else {
            wrongGuesses.add(guess);
            lives--;
            statusLabel.setText("Səhvdir!");
        }

        updateView();
    }

    @FXML
    protected void onNewGame() {
        startNewGame();
    }

    private void startNewGame() {
        Random random = new Random();
        this.secretWord = words.get(random.nextInt(words.size()));
        this.correctGuesses = new HashSet<>();
        this.wrongGuesses = new HashSet<>();
        this.lives = 6;
        statusLabel.setText("Uğurlar!");
        updateView();
    }

    private void updateView() {
        String display = secretWord.chars()
                .mapToObj(c -> {
                    char ch = (char) c;
                    return correctGuesses.contains(ch) ? String.valueOf(ch) : "_";
                })
                .collect(Collectors.joining(" "));
        wordLabel.setText(display);

        livesLabel.setText("Həyatlar: " + lives);

        String wrong = wrongGuesses.stream()
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(" "));
        if (wrong.isEmpty()) {
            lettersRow.getChildren().clear();
        } else {
            lettersRow.getChildren().setAll(new Label("Səhv: " + wrong));
        }

        if (lives <= 0) {
            statusLabel.setText("Uduzdun! Söz: " + secretWord);
            guessButton.setDisable(true);
        } else if (hasWon()) {
            statusLabel.setText("Təbriklər! Qazandın!");
            guessButton.setDisable(true);
        } else {
            guessButton.setDisable(false);
        }

        drawHangman();
    }

    private boolean hasWon() {
        for (char c : secretWord.toCharArray()) {
            if (!correctGuesses.contains(c)) {
                return false;
            }
        }
        return true;
    }

    private void drawHangman() {
        if (canvas == null) {
            return;
        }
        GraphicsContext gc = canvas.getGraphicsContext2D();
        double w = canvas.getWidth();
        double h = canvas.getHeight();

        // Clear
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, w, h);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(3);

        // Draw gallows (static)
        double baseY = h - 20;
        gc.strokeLine(20, baseY, w - 20, baseY);           // base
        gc.strokeLine(60, baseY, 60, 40);                   // vertical
        gc.strokeLine(60, 40, w / 2, 40);                   // top
        gc.strokeLine(w / 2, 40, w / 2, 80);                // rope

        // Draw parts according to wrong guesses
        int wrong = wrongGuesses.size();
        // 1: head
        if (wrong >= 1) {
            gc.strokeOval(w / 2 - 20, 80, 40, 40);
        }
        // 2: body
        if (wrong >= 2) {
            gc.strokeLine(w / 2, 120, w / 2, 190);
        }
        // 3: left arm
        if (wrong >= 3) {
            gc.strokeLine(w / 2, 140, w / 2 - 30, 165);
        }
        // 4: right arm
        if (wrong >= 4) {
            gc.strokeLine(w / 2, 140, w / 2 + 30, 165);
        }
        // 5: left leg
        if (wrong >= 5) {
            gc.strokeLine(w / 2, 190, w / 2 - 25, 230);
        }
        // 6: right leg
        if (wrong >= 6) {
            gc.strokeLine(w / 2, 190, w / 2 + 25, 230);
        }
    }
}
