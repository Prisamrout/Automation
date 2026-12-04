package com.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class configReader {
    private Properties prop;
    public Properties int_prop()
    {
        prop=new Properties();
        try {
            FileInputStream fis =new FileInputStream("src/main/resources/config.properties");
            prop.load(fis);
        } catch (FileNotFoundException e) {

            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
       return prop;
    }
}
