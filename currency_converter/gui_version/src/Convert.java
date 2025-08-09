import javafx.event.*;
import javafx.scene.control.*;

public class Convert implements EventHandler<ActionEvent> {

    private final ComboBox<String> baseDrop;
    private final ComboBox<String> targetDrop;
    private final TextField baseAmount;
    private final TextField resultField;

    public Convert(ComboBox<String> baseDrop, ComboBox<String> targetDrop,TextField baseAmount,TextField resultField)
    {
        this.baseDrop=baseDrop;
        this.targetDrop=targetDrop;
        this.baseAmount=baseAmount;
        this.resultField=resultField;

    }

    public void handle(ActionEvent event)
    {
        String base=baseDrop.getValue();
        String target=targetDrop.getValue();
        String amountText=baseAmount.getText();

        if(base==null || target==null || amountText==null)
        {
            resultField.setText("Fill all Fields");
            return;
        }
        double amount;
        try
        {
            amount=Double.parseDouble(amountText);
        }
        catch (NumberFormatException ex)
        {
            resultField.setText("Invalid Amount");
            return;
        }

        String json=CurrencyApi.getAPIresponse(base);
        if(json==null){
            resultField.setText("API Error");
            return;
        }

        double rate =JSONParser.getExchangeRate(json, target);
        if(rate==-1){
            resultField.setText("Invalid Currency");
            return;
        }

        double result= amount*rate;
        resultField.setText(String.format("%2f%s", result, target));

    }
}
