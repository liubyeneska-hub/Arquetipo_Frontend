package com.base.controller;

import java.io.FileInputStream;
import java.io.InputStream;

import java.util.Properties;

public class propertiesController {
    private static final Properties prop = new Properties();
    private static final String userDir = System.getProperty("user.dir");
    private static final String propFolder = "/src/test/resources/";
    private static final String propCfg = "config.properties";
    private static final String propConfig = userDir + propFolder + propCfg;

    public static String obtenerUsuario() {
        return userDir;
    }

    public static String obtenerProperties(String key) {
        try {
            InputStream inputStream = new FileInputStream(propConfig);
            prop.load(inputStream);
        } catch (Exception e) {
            System.err.println("No se ha podido cargar el archivo properties");
            System.err.println("Ruta: " + propConfig);
            System.err.println(e.getMessage());
        }
        return (String) prop.get(key);
    }
}
