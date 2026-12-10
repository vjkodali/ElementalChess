/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package com.mycompany.elementalchess;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Pane;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

/**
 *
 * @author vijay
 */
public class ElementalChess extends Application {
    
    public boolean isFirstClick = true;
    Player player1 = new Player();
    Player player2 = new Player();
    @Override
    public void start(Stage primaryStage) {
        HBox mainLayout = new HBox(100);
        VBox playerNames = new VBox(10);
        VBox startNewGame = new VBox(10);
        Label player2Label = new Label("Player 2");
        player2Label.setFont(Font.font(null, FontWeight.BOLD, 24));
        Label player1Label = new Label("Player 1");
        player1Label.setFont(Font.font(null, FontWeight.BOLD, 24));
        mainLayout.setPadding(new Insets(10));
        GridPane root = new GridPane();
        //Using nested for loops to create the chess board graphic.
        for (int rank = 0; rank < 8; rank++) {
            for (int file = 0; file < 8; file++) {
                Pane square = new Pane();
                square.setPrefSize(75, 75);
                //Creating the checkerboard pattern.
                if((file + rank) % 2 == 0) {
                    square.setStyle("-fx-background-color: #EEEED2;");
                }
                else {
                    square.setStyle("-fx-background-color: #769656;");
                }
                root.add(square, file, rank);
            }
        }
        Button newGame = new Button("New Game");
        newGame.setStyle("-fx-background-color: #000000; -fx-text-fill: white; -fx-font-size: 25px; -fx-background-radius: 15px; -fx-border-radius: 15px;");
        newGame.setTranslateY(newGame.getTranslateY() + 100);
          newGame.setOnAction(event -> {
              //This boolean condition is to ensure the menu does not generate multiple times if repeatedly clicking "New Game".
            if (isFirstClick) {
               Label inputPlayer = new Label("Please enter a name and element for Player 1:");
               inputPlayer.setFont(Font.font(null, FontWeight.BOLD, 24));
               TextField player1Name = new TextField();
               player1Name.setPromptText("Enter Player 1 name");
               ChoiceBox<String> elementChoiceBox = new ChoiceBox<>();
               elementChoiceBox.getItems().addAll("Earth", "Fire", "Water");
               Button confirmPlayer1 = new Button("Confirm");
               confirmPlayer1.setStyle("-fx-background-color: #000000; -fx-text-fill: white; -fx-font-size: 15px; -fx-background-radius: 15px; -fx-border-radius: 15px;");
               startNewGame.getChildren().add(inputPlayer);
               startNewGame.getChildren().add(player1Name);
               startNewGame.getChildren().add(elementChoiceBox);
               startNewGame.getChildren().add(confirmPlayer1);
               inputPlayer.setTranslateY(inputPlayer.getTranslateY() + 100);
               player1Name.setTranslateY(inputPlayer.getTranslateY() + 10);
               elementChoiceBox.setTranslateY(inputPlayer.getTranslateY() + 10);
               confirmPlayer1.setTranslateY(inputPlayer.getTranslateY() + 10);
               boolean[] isPlayer1 = {true};
               confirmPlayer1.setOnAction(e -> {
                   //This condition differentiates between Player 1 and Player 2 behavior for the menu.
                   if (isPlayer1[0]) {
                   player1.setName(player1Name.getText());
                   player1.setElement(elementChoiceBox.getValue());
                   inputPlayer.setText("Please enter a name and element for Player 2:");
                   player1Name.setPromptText("Enter Player 2 name");
                   player1Name.clear();
                   elementChoiceBox.setValue(null);
                   elementChoiceBox.getItems().remove(player1.getElement());
                   }
                   else {
                       player2.setName(player1Name.getText());
                       player2.setElement(elementChoiceBox.getValue());
                       startNewGame.getChildren().clear();
                       startNewGame.getChildren().add(newGame);
                       //Changing the labels at the chessboard UI.
                       player1Label.setText(player1.getName() + " (" + player1.getElement() + ")");
                       player2Label.setText(player2.getName() + " (" + player2.getElement() + ")");
                       //Setting up the board with the correct color pieces for each player.
                       startGame(player1.getElement(), player2.getElement(), root);
                       Label selectPieceToMove = new Label("Please enter a move:");
                       selectPieceToMove.setFont(Font.font(null, FontWeight.BOLD, 24));
                       TextField pieceToMoveColumn = new TextField();
                       pieceToMoveColumn.setPromptText("col (0 at top, 7 at bottom)");
                       TextField pieceToMoveRow = new TextField();
                       pieceToMoveRow.setPromptText("row (0 at left, 7 at right)");
                       Label whereToMove = new Label("Where should the piece move?");
                       whereToMove.setFont(Font.font(null, FontWeight.BOLD, 24));
                       TextField whereToMovePieceColumn = new TextField();
                       whereToMovePieceColumn.setPromptText("col (0 at top, 7 at bottom)");
                       TextField whereToMovePieceRow = new TextField();
                       whereToMovePieceRow.setPromptText("row (0 at left, 7 at right)");
                       Button playMove = new Button("Play Move");
                       playMove.setStyle("-fx-background-color: #000000; -fx-text-fill: white; -fx-font-size: 15px; -fx-background-radius: 15px; -fx-border-radius: 15px;");
                       startNewGame.getChildren().add(selectPieceToMove);
                       startNewGame.getChildren().add(pieceToMoveColumn);
                       startNewGame.getChildren().add(pieceToMoveRow);
                       startNewGame.getChildren().add(whereToMove);
                       startNewGame.getChildren().add(whereToMovePieceColumn);
                       startNewGame.getChildren().add(whereToMovePieceRow);
                       startNewGame.getChildren().add(playMove);
                       playMove.setOnAction(event2 -> {
                           int targetColumn = Integer.parseInt(whereToMovePieceColumn.getText());
                           int targetRow = Integer.parseInt(whereToMovePieceRow.getText());
                           //Removes a piece if it is on the target square (captured).
                           root.getChildren().removeIf(node -> 
                                node instanceof ImageView &&
                                GridPane.getColumnIndex(node) != null && GridPane.getColumnIndex(node) == targetColumn &&
                                GridPane.getRowIndex(node) != null && GridPane.getRowIndex(node) == targetRow
                            );
                           int startingColumn = Integer.parseInt(pieceToMoveColumn.getText());
                           int startingRow = Integer.parseInt(pieceToMoveRow.getText());
                           //Moves a piece to another square in the grid.
                           for (Node node : root.getChildren()) {
                                if (node instanceof ImageView) {
                                    int col = GridPane.getColumnIndex(node) == null ? 0 : GridPane.getColumnIndex(node);

                                    int row = GridPane.getRowIndex(node) == null ? 0 : GridPane.getRowIndex(node);

                                    if (col == startingColumn && row == startingRow) {
                                        GridPane.setColumnIndex(node, targetColumn);
                                        GridPane.setRowIndex(node, targetRow);
                                        break;
                                    }
                                }
                            }
                       });
                       selectPieceToMove.setTranslateY(inputPlayer.getTranslateY() + 100);
                       pieceToMoveColumn.setTranslateY(inputPlayer.getTranslateY() + 100);
                       pieceToMoveRow.setTranslateY(inputPlayer.getTranslateY() + 100);
                       whereToMove.setTranslateY(inputPlayer.getTranslateY() + 100);
                       whereToMovePieceColumn.setTranslateY(inputPlayer.getTranslateY() + 100);
                       whereToMovePieceRow.setTranslateY(inputPlayer.getTranslateY() + 100);
                       playMove.setTranslateY(inputPlayer.getTranslateY()+100);
                   }
                   isPlayer1[0] = !isPlayer1[0];
                   });
               //Makes the "New Game" button unclickable.
                isFirstClick = false;
            }
        });
        
        playerNames.getChildren().addAll(player2Label, root, player1Label);
        startNewGame.getChildren().addAll(newGame);
        mainLayout.getChildren().addAll(playerNames, startNewGame);
        Scene scene = new Scene(mainLayout, 600, 600);
        
        primaryStage.setTitle("Elemental Chess");
        primaryStage.setScene(scene);
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }
    
    //This method handles setting up the pieces in the board for all possible board setups.
    public void startGame(String player1Element, String player2Element, GridPane board)
    {
        if (player1Element.equals("Earth")) {
            EarthPawn earthPawn1 = new EarthPawn();
            EarthPawn earthPawn2 = new EarthPawn();
            EarthPawn earthPawn3 = new EarthPawn();
            EarthPawn earthPawn4 = new EarthPawn();
            EarthPawn earthPawn5 = new EarthPawn();
            EarthPawn earthPawn6 = new EarthPawn();
            EarthPawn earthPawn7 = new EarthPawn();
            EarthPawn earthPawn8 = new EarthPawn();
            EarthKnight earthKnight1 = new EarthKnight();
            EarthKnight earthKnight2 = new EarthKnight();
            EarthBishop earthBishop1 = new EarthBishop();
            EarthBishop earthBishop2 = new EarthBishop();
            EarthRook earthRook1 = new EarthRook();
            EarthRook earthRook2 = new EarthRook();
            EarthQueen earthQueen = new EarthQueen();
            EarthKing earthKing = new EarthKing();
            board.add(earthPawn1.getImageView(), 0, 6);
            board.add(earthPawn2.getImageView(), 1, 6);
            board.add(earthPawn3.getImageView(), 2, 6);
            board.add(earthPawn4.getImageView(), 3, 6);
            board.add(earthPawn5.getImageView(), 4, 6);
            board.add(earthPawn6.getImageView(), 5, 6);
            board.add(earthPawn7.getImageView(), 6, 6);
            board.add(earthPawn8.getImageView(), 7, 6);
            board.add(earthKnight1.getImageView(), 1, 7);
            board.add(earthKnight2.getImageView(), 6, 7);
            board.add(earthBishop1.getImageView(), 2, 7);
            board.add(earthBishop2.getImageView(), 5, 7);
            board.add(earthRook1.getImageView(), 0, 7);
            board.add(earthRook2.getImageView(), 7, 7);
            board.add(earthQueen.getImageView(), 3, 7);
            board.add(earthKing.getImageView(), 4, 7);
        }
        else if (player1Element.equals("Fire")) {
            FirePawn firePawn1 = new FirePawn();
            FirePawn firePawn2 = new FirePawn();
            FirePawn firePawn3 = new FirePawn();
            FirePawn firePawn4 = new FirePawn();
            FirePawn firePawn5 = new FirePawn();
            FirePawn firePawn6 = new FirePawn();
            FirePawn firePawn7 = new FirePawn();
            FirePawn firePawn8 = new FirePawn();
            FireKnight fireKnight1 = new FireKnight();
            FireKnight fireKnight2 = new FireKnight();
            FireBishop fireBishop1 = new FireBishop();
            FireBishop fireBishop2 = new FireBishop();
            FireRook fireRook1 = new FireRook();
            FireRook fireRook2 = new FireRook();
            FireQueen fireQueen = new FireQueen();
            FireKing fireKing = new FireKing();
            board.add(firePawn1.getImageView(), 0, 6);
            board.add(firePawn2.getImageView(), 1, 6);
            board.add(firePawn3.getImageView(), 2, 6);
            board.add(firePawn4.getImageView(), 3, 6);
            board.add(firePawn5.getImageView(), 4, 6);
            board.add(firePawn6.getImageView(), 5, 6);
            board.add(firePawn7.getImageView(), 6, 6);
            board.add(firePawn8.getImageView(), 7, 6);
            board.add(fireKnight1.getImageView(), 1, 7);
            board.add(fireKnight2.getImageView(), 6, 7);
            board.add(fireBishop1.getImageView(), 2, 7);
            board.add(fireBishop2.getImageView(), 5, 7);
            board.add(fireRook1.getImageView(), 0, 7);
            board.add(fireRook2.getImageView(), 7, 7);
            board.add(fireQueen.getImageView(), 3, 7);
            board.add(fireKing.getImageView(), 4, 7);
        }
        else {
            WaterPawn waterPawn1 = new WaterPawn();
            WaterPawn waterPawn2 = new WaterPawn();
            WaterPawn waterPawn3 = new WaterPawn();
            WaterPawn waterPawn4 = new WaterPawn();
            WaterPawn waterPawn5 = new WaterPawn();
            WaterPawn waterPawn6 = new WaterPawn();
            WaterPawn waterPawn7 = new WaterPawn();
            WaterPawn waterPawn8 = new WaterPawn();
            WaterKnight waterKnight1 = new WaterKnight();
            WaterKnight waterKnight2 = new WaterKnight();
            WaterBishop waterBishop1 = new WaterBishop();
            WaterBishop waterBishop2 = new WaterBishop();
            WaterRook waterRook1 = new WaterRook();
            WaterRook waterRook2 = new WaterRook();
            WaterQueen waterQueen = new WaterQueen();
            WaterKing waterKing = new WaterKing();
            board.add(waterPawn1.getImageView(), 0, 6);
            board.add(waterPawn2.getImageView(), 1, 6);
            board.add(waterPawn3.getImageView(), 2, 6);
            board.add(waterPawn4.getImageView(), 3, 6);
            board.add(waterPawn5.getImageView(), 4, 6);
            board.add(waterPawn6.getImageView(), 5, 6);
            board.add(waterPawn7.getImageView(), 6, 6);
            board.add(waterPawn8.getImageView(), 7, 6);
            board.add(waterKnight1.getImageView(), 1, 7);
            board.add(waterKnight2.getImageView(), 6, 7);
            board.add(waterBishop1.getImageView(), 2, 7);
            board.add(waterBishop2.getImageView(), 5, 7);
            board.add(waterRook1.getImageView(), 0, 7);
            board.add(waterRook2.getImageView(), 7, 7);
            board.add(waterQueen.getImageView(), 3, 7);
            board.add(waterKing.getImageView(), 4, 7);
        }
        if (player2Element.equals("Earth")) {
            EarthPawn earthPawn1 = new EarthPawn();
            EarthPawn earthPawn2 = new EarthPawn();
            EarthPawn earthPawn3 = new EarthPawn();
            EarthPawn earthPawn4 = new EarthPawn();
            EarthPawn earthPawn5 = new EarthPawn();
            EarthPawn earthPawn6 = new EarthPawn();
            EarthPawn earthPawn7 = new EarthPawn();
            EarthPawn earthPawn8 = new EarthPawn();
            EarthKnight earthKnight1 = new EarthKnight();
            EarthKnight earthKnight2 = new EarthKnight();
            EarthBishop earthBishop1 = new EarthBishop();
            EarthBishop earthBishop2 = new EarthBishop();
            EarthRook earthRook1 = new EarthRook();
            EarthRook earthRook2 = new EarthRook();
            EarthQueen earthQueen = new EarthQueen();
            EarthKing earthKing = new EarthKing();
            board.add(earthPawn1.getImageView(), 0, 1);
            board.add(earthPawn2.getImageView(), 1, 1);
            board.add(earthPawn3.getImageView(), 2, 1);
            board.add(earthPawn4.getImageView(), 3, 1);
            board.add(earthPawn5.getImageView(), 4, 1);
            board.add(earthPawn6.getImageView(), 5, 1);
            board.add(earthPawn7.getImageView(), 6, 1);
            board.add(earthPawn8.getImageView(), 7, 1);
            board.add(earthKnight1.getImageView(), 1, 0);
            board.add(earthKnight2.getImageView(), 6, 0);
            board.add(earthBishop1.getImageView(), 2, 0);
            board.add(earthBishop2.getImageView(), 5, 0);
            board.add(earthRook1.getImageView(), 0, 0);
            board.add(earthRook2.getImageView(), 7, 0);
            board.add(earthQueen.getImageView(), 3, 0);
            board.add(earthKing.getImageView(), 4, 0);
        }
        else if (player2Element.equals("Fire")) {
            FirePawn firePawn1 = new FirePawn();
            FirePawn firePawn2 = new FirePawn();
            FirePawn firePawn3 = new FirePawn();
            FirePawn firePawn4 = new FirePawn();
            FirePawn firePawn5 = new FirePawn();
            FirePawn firePawn6 = new FirePawn();
            FirePawn firePawn7 = new FirePawn();
            FirePawn firePawn8 = new FirePawn();
            FireKnight fireKnight1 = new FireKnight();
            FireKnight fireKnight2 = new FireKnight();
            FireBishop fireBishop1 = new FireBishop();
            FireBishop fireBishop2 = new FireBishop();
            FireRook fireRook1 = new FireRook();
            FireRook fireRook2 = new FireRook();
            FireQueen fireQueen = new FireQueen();
            FireKing fireKing = new FireKing();
            board.add(firePawn1.getImageView(), 0, 1);
            board.add(firePawn2.getImageView(), 1, 1);
            board.add(firePawn3.getImageView(), 2, 1);
            board.add(firePawn4.getImageView(), 3, 1);
            board.add(firePawn5.getImageView(), 4, 1);
            board.add(firePawn6.getImageView(), 5, 1);
            board.add(firePawn7.getImageView(), 6, 1);
            board.add(firePawn8.getImageView(), 7, 1);
            board.add(fireKnight1.getImageView(), 1, 0);
            board.add(fireKnight2.getImageView(), 6, 0);
            board.add(fireBishop1.getImageView(), 2, 0);
            board.add(fireBishop2.getImageView(), 5, 0);
            board.add(fireRook1.getImageView(), 0, 0);
            board.add(fireRook2.getImageView(), 7, 0);
            board.add(fireQueen.getImageView(), 3, 0);
            board.add(fireKing.getImageView(), 4, 0);
        }
        else {
            WaterPawn waterPawn1 = new WaterPawn();
            WaterPawn waterPawn2 = new WaterPawn();
            WaterPawn waterPawn3 = new WaterPawn();
            WaterPawn waterPawn4 = new WaterPawn();
            WaterPawn waterPawn5 = new WaterPawn();
            WaterPawn waterPawn6 = new WaterPawn();
            WaterPawn waterPawn7 = new WaterPawn();
            WaterPawn waterPawn8 = new WaterPawn();
            WaterKnight waterKnight1 = new WaterKnight();
            WaterKnight waterKnight2 = new WaterKnight();
            WaterBishop waterBishop1 = new WaterBishop();
            WaterBishop waterBishop2 = new WaterBishop();
            WaterRook waterRook1 = new WaterRook();
            WaterRook waterRook2 = new WaterRook();
            WaterQueen waterQueen = new WaterQueen();
            WaterKing waterKing = new WaterKing();
            board.add(waterPawn1.getImageView(), 0, 1);
            board.add(waterPawn2.getImageView(), 1, 1);
            board.add(waterPawn3.getImageView(), 2, 1);
            board.add(waterPawn4.getImageView(), 3, 1);
            board.add(waterPawn5.getImageView(), 4, 1);
            board.add(waterPawn6.getImageView(), 5, 1);
            board.add(waterPawn7.getImageView(), 6, 1);
            board.add(waterPawn8.getImageView(), 7, 1);
            board.add(waterKnight1.getImageView(), 1, 0);
            board.add(waterKnight2.getImageView(), 6, 0);
            board.add(waterBishop1.getImageView(), 2, 0);
            board.add(waterBishop2.getImageView(), 5, 0);
            board.add(waterRook1.getImageView(), 0, 0);
            board.add(waterRook2.getImageView(), 7, 0);
            board.add(waterQueen.getImageView(), 3, 0);
            board.add(waterKing.getImageView(), 4, 0);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}