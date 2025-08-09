import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;


public class CurrencyApi {

    public static String apiKey=Config.API_KEY;

    public static String getAPIresponse(String base)
    {
        String apiUrl="https://v6.exchangerate-api.com/v6/"+apiKey+"/latest/"+base;
        try
        {
            URL url=new URL(apiUrl);
            HttpURLConnection con=(HttpURLConnection)url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in=new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder response=new StringBuilder();

            while((inputLine = in.readLine()) != null)
            {
                response.append(inputLine);
            }
            in.close();

            return response.toString();
        }

        catch (Exception e)
        {
            System.out.println("Error fetching API data:" + e.getMessage());
            return null;
        }

    }
}
