import java.util.*;
public class convertCurrency {

    static Scanner sc=new Scanner(System.in);


    public static void main(String[] args)
    {
        String base=UserInput.getBaseCurrency();
        String target=UserInput.getTargetCurency();
        double amount=UserInput.getAmount();

        String json=CurrencyApi.getAPIresponse(base);
        if(json==null)return;

        double rate=JSONParser.getExchangeRate(json,target);
        if(rate==-1)return;

        double result=amount*rate;
        System.out.printf("Converted Amount:%2f%s\n", result,target);
        sc.close();

    }
}
