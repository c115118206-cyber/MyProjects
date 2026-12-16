package mis.javafxtemp;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Temp_APP extends Application {

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        Label CLabel = new Label("攝氏溫度(℃) : ");
        TextField CField = new TextField();

        Button calcButton = new Button("計算華氏溫度(°F)");
        Label resultLabel = new Label();

        grid.add(CLabel, 0, 0);
        grid.add(CField, 1, 0);
        grid.add(calcButton, 0, 1);
        grid.add(resultLabel, 0, 2);

        calcButton.setOnAction(e -> {
            try {
                int C = Integer.parseInt(CField.getText().trim());
                
                Temperature temp = new Temperature(C);

                double F = temp.getF();
                
                String result = temp.getresult();

                resultLabel.setText(String.format("華氏(°F) : %.1f°F , %s", F, result));

            } catch (NumberFormatException ex) {

                resultLabel.setText("請輸入數字！");

            }
        });

        stage.setScene(new Scene(grid, 350, 200));
        stage.setTitle("Temperature Calculator");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
