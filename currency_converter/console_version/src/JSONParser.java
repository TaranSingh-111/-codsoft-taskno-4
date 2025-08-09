import org.json.JSONObject;
public class JSONParser {

    public static double getExchangeRate(String json, String target)
    {
        try
        {
            JSONObject obj =new JSONObject(json);
            JSONObject rates=obj.getJSONObject("conversion_rates");

            if(!rates.has(target))
            {
                System.out.println("Invalid Target Currency");
                return -1;
            }

            return rates.getDouble(target);
        }

        catch(Exception e)
        {
            System.out.println("Error parsing JSON:" + e.getMessage());
            return -1;
        }
    }
}
