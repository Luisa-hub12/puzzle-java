package school.coda.javafx.puzzle;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PuzzleApplication extends Application {

    private ImageView selectedTile = null;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        int tileSize = 120;

        List<ImageView> tiles = new ArrayList<>();
        for (int i = 1; i <= 16; i++) {
            String path = "/school/coda/javafx/puzzle/duchess_4x4_split/duchess_"
                    + String.format("%02d", i) + ".png";
            Image image = new Image(getClass().getResourceAsStream(path));
            ImageView tile = new ImageView(image);
            tile.setFitWidth(tileSize);
            tile.setFitHeight(tileSize);
            tile.setPreserveRatio(false);
            tile.setOnMouseClicked(e -> handleClick(tile));
            tiles.add(tile);
        }
        Collections.shuffle(tiles);

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                grid.add(tiles.get(row * 4 + col), col, row);
            }
        }

        Scene scene = new Scene(grid);
        stage.setTitle("Puzzle!");
        stage.setScene(scene);
        stage.show();
    }

    private void handleClick(ImageView tile) {
        if (selectedTile == null) {
            selectedTile = tile;
            tile.setStyle("-fx-border-color: red; -fx-border-width: 3;");
        } else {
            Image temp = selectedTile.getImage();
            selectedTile.setImage(tile.getImage());
            tile.setImage(temp);

            selectedTile.setStyle(""); // enlever la bordure
            selectedTile = null;
        }
    }
}