package Utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.io.FileReader;

public class DataUtils {

    public static String gettingJsonData(String key)  {
        try {
            FileReader reader = new FileReader("D:\\Automation_Projects\\Appium\\GeneralStoreMobileAutomation\\src\\test\\resources\\TestData\\loginData.json");
            JsonElement jsonElement = JsonParser.parseReader(reader);
            return jsonElement.getAsJsonObject().get(key).getAsString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }
}
