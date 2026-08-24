package br.com.joel.jogocultura;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.animation.*;
import javafx.util.Duration;
import java.util.*;

public class Main extends Application {
    private Stage stage;
    private final BoardGame game = new BoardGame();
    private final Map<Integer, Circle> pieces = new HashMap<>();
    private Label turnLabel, diceLabel, statusLabel;
    private Button rollButton;
    private GridPane board;

    private final String[] topics = {
        "Início", "Terreiro", "Atabaque", "Natureza",
        "Vestimentas", "Ancestralidade", "Preconceito", "Guardiões"
    };

    @Override public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Caminhos da Ancestralidade — Cultura do Candomblé");
        showStart();
    }

    private void showStart() {
        VBox box = new VBox(22);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(45));
        box.setStyle("-fx-background-color: linear-gradient(to bottom right,#32104f,#8d285e,#d38b31);");

        Label title = label("CAMINHOS DA ANCESTRALIDADE", 34, Color.WHITE);
        Label sub = label("Uma jornada educativa pela cultura do Candomblé", 18, Color.web("#fff1d0"));
        Label info = label("Jogo para 2 pessoas • aprenda • responda • avance", 15, Color.WHITE);

        Button start = button("COMEÇAR JORNADA", "#f4c542");
        start.setOnAction(e -> showPlayers());

        Button about = button("COMO JOGAR", "#ffffff");
        about.setOnAction(e -> showAlert("Como jogar",
            "Cada pessoa lança o dado e avança pelo tabuleiro.\n\n" +
            "Nas casas de conhecimento aparece uma carta-desafio. " +
            "Se acertar, você consolida aquela casa como seu último ponto seguro. " +
            "Se errar, volta para o último ponto seguro.\n\n" +
            "O primeiro jogador a chegar ao Guardião vence a jornada."));

        box.getChildren().addAll(title, sub, info, start, about);
        setScene(box, 1000, 720);
    }

    private void showPlayers() {
        VBox box = new VBox(20);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(40));
        box.setStyle("-fx-background-color:#f8f0e4;");

        Label title = label("ESCOLHA OS GUARDIÕES", 30, Color.web("#3a174f"));
        TextField p1 = new TextField("Jogador 1");
        TextField p2 = new TextField("Jogador 2");
        p1.setMaxWidth(380); p2.setMaxWidth(380);
        p1.setStyle("-fx-font-size:18px;-fx-padding:12px;");
        p2.setStyle("-fx-font-size:18px;-fx-padding:12px;");

        Button begin = button("ENTRAR NO TABULEIRO", "#6e2b73");
        begin.setOnAction(e -> {
            game.setup(p1.getText().isBlank() ? "Jogador 1" : p1.getText(),
                       p2.getText().isBlank() ? "Jogador 2" : p2.getText());
            showGame();
        });

        box.getChildren().addAll(title,
            label("Nome do primeiro jogador", 16, Color.web("#3a174f")), p1,
            label("Nome do segundo jogador", 16, Color.web("#3a174f")), p2, begin);
        setScene(box, 1000, 720);
    }

    private void showGame() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:#efe4d0;");

        VBox top = new VBox(5);
        top.setAlignment(Pos.CENTER);
        top.setPadding(new Insets(14));
        top.setStyle("-fx-background-color:#3a174f;");
        turnLabel = label("", 22, Color.WHITE);
        statusLabel = label("Leia a casa e lance o dado.", 14, Color.web("#ffe9b0"));
        top.getChildren().addAll(turnLabel, statusLabel);

        board = new GridPane();
        board.setAlignment(Pos.CENTER);
        board.setHgap(12); board.setVgap(12);
        board.setPadding(new Insets(25));
        drawBoard();

        VBox side = new VBox(16);
        side.setAlignment(Pos.TOP_CENTER);
        side.setPadding(new Insets(25));
        side.setPrefWidth(250);
        side.setStyle("-fx-background-color:#fff9f0;");
        diceLabel = label("🎲", 58, Color.web("#3a174f"));
        rollButton = button("LANÇAR DADO", "#c76b29");
        rollButton.setOnAction(e -> rollDice());
        Button rules = button("REGRAS", "#6e2b73");
        rules.setOnAction(e -> showAlert("Regras",
            "1. Lance o dado.\n2. Avance casa por casa.\n3. Ao parar numa casa de conhecimento, responda ao desafio.\n" +
            "4. Acertou: a casa vira seu novo ponto seguro.\n5. Errou: volte ao último ponto seguro.\n6. Chegue ao Guardião para vencer."));
        Button exit = button("MENU", "#777");
        exit.setOnAction(e -> showStart());
        side.getChildren().addAll(label("DADO", 16, Color.web("#3a174f")), diceLabel, rollButton, rules, exit);

        root.setTop(top); root.setCenter(board); root.setRight(side);
        setScene(root, 1200, 760);
        updateTurn();
    }

    private void drawBoard() {
        board.getChildren().clear();
        for (int i=0;i<8;i++) {
            VBox cell = new VBox(5);
            cell.setAlignment(Pos.CENTER);
            cell.setPrefSize(145, 105);
            String bg = switch(i) {
                case 1 -> "#7b4f9d"; case 2 -> "#c77736"; case 3 -> "#5c8d62";
                case 4 -> "#bd7190"; case 5 -> "#8c6849"; case 6 -> "#a44949";
                case 7 -> "#d2a632"; default -> "#4b3a5c";
            };
            cell.setStyle("-fx-background-color:"+bg+";-fx-background-radius:18;");
            Label num = label(i == 0 ? "★" : String.valueOf(i), 24, Color.WHITE);
            Label name = label(topics[i], 14, Color.WHITE);
            cell.getChildren().addAll(num,name);
            if (i == 0) {
                board.add(cell, 0, 0);
            } else {
                int row = (i-1)/4, col = (i-1)%4;
                if (row % 2 == 1) col = 3-col;
                board.add(cell, col, row+1);
            }
            if (i > 0 && i < 7) {
                Label type = label("DESAFIO", 10, Color.web("#fff2c9"));
                cell.getChildren().add(type);
            }
        }
        // pieces
        for (int p=1;p<=2;p++) {
            Circle c = new Circle(12, p==1 ? Color.web("#f2c94c") : Color.web("#55a6c8"));
            c.setStroke(Color.WHITE); c.setStrokeWidth(3);
            pieces.put(p,c);
            board.add(c, 0, 0);
        }
        updatePiecePositions();
    }

    private void updatePiecePositions() {
        for (int p=1;p<=2;p++) {
            int pos = game.player(p).position();
            int idx = Math.min(pos,7);
            int col=0,row=0;
            if (idx == 0) { col=0; row=0; }
            else { row=(idx-1)/4+1; col=(idx-1)%4; if (((idx-1)/4)%2==1) col=3-col; }
            GridPane.setColumnIndex(pieces.get(p), col);
            GridPane.setRowIndex(pieces.get(p), row);
        }
    }

    private void rollDice() {
        rollButton.setDisable(true);
        Timeline spin = new Timeline();
        Random r = new Random();
        for (int i=0;i<12;i++) {
            final int n=i;
            spin.getKeyFrames().add(new KeyFrame(Duration.millis(i*70), e -> diceLabel.setText(die(r.nextInt(6)+1))));
        }
        spin.setOnFinished(e -> {
            int result = game.roll();
            diceLabel.setText(die(result));
            animatePieceMove(game.currentPlayerNumber(), result);
        });
        spin.play();
    }

    private void animatePieceMove(int player, int steps) {
        int startPosition = Math.max(
                0,
                game.player(player).position() - steps
        );

        final int initialPosition = startPosition;

        Timeline t = new Timeline();

        for (int i = 1; i <= steps; i++) {

            final int s = i;

            t.getKeyFrames().add(
                    new KeyFrame(
                            Duration.millis(i * 180),
                            e -> {
                                game.player(player).setPosition(
                                        Math.min(initialPosition + s, 7)
                                );

                                updatePiecePositions();
                            }
                    )
            );
        }
        t.setOnFinished(e -> {
            game.resolveLanding();
            updatePiecePositions();
            if (game.winner() != null) {
                showWinner(game.winner());
            } else if (game.pendingChallenge()) {
                showChallenge();
            } else {
                updateTurn(); rollButton.setDisable(false);
            }
        });
        t.play();
    }

    private void showChallenge() {
        Challenge c = game.challenge();
        VBox box = new VBox(15);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(35));
        box.setStyle("-fx-background-color:#fff9f0;");
        Label title = label("CARTA DE DESAFIO", 28, Color.web("#6e2b73"));
        Label topic = label(c.topic(), 20, Color.web("#c76b29"));
        Label question = label(c.question(), 19, Color.web("#222"));
        question.setWrapText(true); question.setMaxWidth(720);
        ToggleGroup group = new ToggleGroup();
        VBox answers = new VBox(10);
        for(int i=0;i<c.options().length;i++){
            RadioButton rb = new RadioButton(c.options()[i]);
            rb.setToggleGroup(group); rb.setUserData(i);
            rb.setStyle("-fx-font-size:17px;");
            answers.getChildren().add(rb);
        }
        Button answer = button("CONFIRMAR RESPOSTA", "#6e2b73");
        answer.setOnAction(e -> {
            RadioButton selected = (RadioButton) group.getSelectedToggle();
            if(selected==null) return;
            boolean ok = ((int)selected.getUserData()) == c.correct();
            game.answer(ok);
            if(ok) showAlert("Você acertou! 🌿", c.explanation());
            else showAlert("Vamos aprender juntos", c.explanation() + "\n\nVocê voltou ao seu último ponto seguro.");
            showGame();
        });
        box.getChildren().addAll(title, topic, question, answers, answer);
        setScene(box, 1000, 720);
    }

    private void showWinner(Player p) {
        VBox box = new VBox(18);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(45));
        box.setStyle("-fx-background-color:linear-gradient(to bottom right,#3a174f,#b66b31);");
        box.getChildren().addAll(
            label("🏆 JORNADA CONCLUÍDA 🏆", 32, Color.WHITE),
            label(p.name()+" chegou ao Guardião!", 25, Color.web("#ffe6a6")),
            label("“Ser guardião da cultura é conhecer, respeitar, preservar e compartilhar as histórias que atravessam gerações.”", 20, Color.WHITE),
            label("Que a memória dos ancestrais siga viva no conhecimento e no respeito.", 17, Color.WHITE)
        );
        Button again = button("JOGAR NOVAMENTE", "#f4c542");
        again.setOnAction(e -> showPlayers());
        box.getChildren().add(again);
        setScene(box, 1000, 720);
    }

    private String die(int n) { return switch(n){case 1->"⚀";case 2->"⚁";case 3->"⚂";case 4->"⚃";case 5->"⚄";default->"⚅";}; }

    private void updateTurn() {
        Player p=game.currentPlayer();
        turnLabel.setText("Vez de "+p.name()+" • Casa "+p.position());
        statusLabel.setText("Ponto seguro: casa "+p.safePosition()+" • Tema: "+topics[Math.min(p.position(),7)]);
    }

    private Button button(String text, String color) {
        Button b=new Button(text);
        b.setStyle("-fx-background-color:"+color+";-fx-text-fill:white;-fx-font-size:16px;-fx-font-weight:bold;-fx-padding:13px 22px;-fx-background-radius:12;");
        b.setMinWidth(240);
        return b;
    }

    private Label label(String text,double size,Color color){
        Label l=new Label(text); l.setStyle("-fx-font-size:"+size+"px;-fx-font-weight:bold;"); l.setTextFill(color); return l;
    }

    private void showAlert(String title,String text){ Alert a=new Alert(Alert.AlertType.INFORMATION); a.setTitle(title); a.setHeaderText(null); a.setContentText(text); a.getDialogPane().setMinWidth(520); a.showAndWait(); }
    private void setScene(javafx.scene.Parent p,double w,double h){ stage.setScene(new Scene(p,w,h)); stage.show(); }
    public static void main(String[] args){ launch(args); }
}
