package school.coda.javafx.puzzle;

import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

    public class PuzzleInteractifFX extends Application {

        // Variable pour mémoriser la première pièce cliquée
        private ImageView pieceSelectionnee = null;

        @Override
        public void start(Stage primaryStage) {
            // Charger l'image
            java.io.InputStream imageStream = getClass().getResourceAsStream("/school/coda/javafx/puzzle/duchess_4x4_split/image_0.png");
            if (imageStream == null) {
                throw new IllegalArgumentException("Image introuvable ! Vérifie que le chemin et le nom sont exacts dans tes ressources.");
            }

            Image image = new Image(imageStream);

            if (image.isError()) {
                System.out.println("Erreur de chargement de l'image. Vérifie le chemin !");
                return;
            }

            // 2. Calculer la taille d'une pièce
            int colonnes = 4;
            int lignes = 4;
            double pieceWidth = image.getWidth() / colonnes;
            double pieceHeight = image.getHeight() / lignes;

            List<ImageView> pieces = new ArrayList<>();

            // Effet visuel pour la pièce sélectionnée (une ombre rouge)
            DropShadow effetSelection = new DropShadow(100, Color.RED);

            // 3. Boucler pour créer les 16 pièces avec leurs événements de clic
            for (int y = 0; y < lignes; y++) {
                for (int x = 0; x < colonnes; x++) {
                    ImageView imageView = new ImageView(image);

                    Rectangle2D viewport = new Rectangle2D(
                            x * pieceWidth, y * pieceHeight, pieceWidth, pieceHeight
                    );
                    imageView.setViewport(viewport);
                    imageView.setStyle("-fx-border-color: black; -fx-border-width: 1;");

                    // GESTION DU CLIC
                    imageView.setOnMouseClicked(event -> {
                        if (pieceSelectionnee == null) {
                            // Cas 1 : On sélectionne la pièce
                            pieceSelectionnee = imageView;
                            imageView.setEffect(effetSelection);

                            // On passe la pièce au premier plan
                            imageView.toFront();

                        } else if (pieceSelectionnee == imageView) {
                            // Cas 2 : On annule
                            pieceSelectionnee.setEffect(null);
                            pieceSelectionnee = null;
                        } else {
                            // Cas 3 : On échange
                            Rectangle2D tempViewport = pieceSelectionnee.getViewport();
                            pieceSelectionnee.setViewport(imageView.getViewport());
                            imageView.setViewport(tempViewport);

                            pieceSelectionnee.setEffect(null);
                            pieceSelectionnee = null;
                        }
                    });

                    pieces.add(imageView);
                }
            }

            // Mélanger les pièces
            Collections.shuffle(pieces);

            // Placer les pièces dans la grille
            GridPane grid = new GridPane();
            int index = 0;
            for (int y = 0; y < lignes; y++) {
                for (int x = 0; x < colonnes; x++) {
                    grid.add(pieces.get(index), x, y);
                    index++;
                }
            }

            // Afficher la fenêtre
            Scene scene = new Scene(grid);
            primaryStage.setScene(scene);
            primaryStage.setTitle("Puzzle Interactif - Clique pour échanger !");
            primaryStage.show();
        }

        public static void main(String[] args) {
            launch(args);
        }
    }