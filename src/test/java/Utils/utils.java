package Utils;


import org.apache.commons.configuration.ConfigurationException;
import org.apache.commons.configuration.PropertiesConfiguration;



public class utils {

    public static void saveData(String key , String value) throws ConfigurationException {
        PropertiesConfiguration configuration = new PropertiesConfiguration(".\\src\\test\\resources\\config.properties");
        configuration.setProperty(key,value);
        configuration.save();


    }
    public static int randomGenerate(int min ,int max)
    {
        double random=Math.random()*(max-min)+min;
        return (int)random;
    }

}
