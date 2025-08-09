import javafx.application.*;
import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.stage.*;
import javafx.scene.layout.*;
import javafx.scene.control.*;

public class convertCurrency extends Application{

    public void start(Stage stage)
    {
        //title
        Label title =new Label("Currency Converter");
        title.setStyle("-fx-font-size: 20; -fx-padding:10;");

        //left
        ComboBox<String> baseDrop=new ComboBox<>();
        baseDrop.getItems().addAll("USD","EUR","INR","GBP","JPY","AUD","CAD","CHF","CNY","NZD");
        baseDrop.setPromptText("Base Currency");

        TextField baseAmount=new TextField();
        baseAmount.setPromptText("Amount");
        VBox leftBox=new VBox(5,baseDrop,baseAmount);

        //center
        Button gobtn=new Button("GO");
        VBox centerBox=new VBox(gobtn);
        centerBox.setStyle("-fx-alignment:center;");

        //right
        ComboBox<String> targetDrop=new ComboBox<>();
        targetDrop.getItems().addAll("USD","EUR","INR","GBP","JPY","AUD","CAD","CHF","CNY","NZD");
        targetDrop.setPromptText("Target Currency");

        TextField resultField=new TextField();
        resultField.setEditable(false);
        VBox rightBox=new VBox(5,targetDrop,resultField);

        //main HBox
        HBox mainBox=new HBox(20,leftBox,centerBox,rightBox);
        mainBox.setStyle("-fx-padding:20;-fx-alignment:center;");

        //rootVBox
        VBox root=new VBox(10,title,mainBox);
        root.setAlignment(Pos.CENTER);

        gobtn.setOnAction(new Convert(baseDrop, targetDrop, baseAmount,resultField));

        Scene scene=new Scene(root,600,300);
        stage.setScene(scene);
        stage.setTitle("Currency Converter");
        stage.show();
    }

    public static void main(String[] args)
    {
        launch(args);
    }
}
