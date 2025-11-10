package utils;

import exceptions.ApiException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


public class ConfigLoader {

    private Properties properties = new Properties();
    public ConfigLoader() {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("resources/test.properties")) {
            if (inputStream == null) {
                throw new ApiException("File not found.");
            }

            properties.load(inputStream);
        }
        catch (IOException e) {
            throw new ApiException(e.getMessage());
        }
    }

    public String get(String key){
        if (key == null || key.isEmpty()) {
            System.out.println("Invalid key.");
            return null;
        }
      return properties.getProperty(key);
    }

}
