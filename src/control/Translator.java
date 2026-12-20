/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 *
 * @author 2005m
 */
public class Translator {

    private Locale locale;
    private Map<String, String> dictionary;

    Translator(String fileName) {
        dictionary = new HashMap<>();
        locale = Locale.getDefault();
        try (BufferedReader br = new BufferedReader(new FileReader("./config/" + fileName))) {
            String line;
            String[] splitedData;
            while ((line = br.readLine()) != null) {
                splitedData = line.split("-", 2);
                if (splitedData.length == 2) {
                    if ("__locale__".equals(splitedData[0])) {
                        locale = Locale.forLanguageTag(splitedData[1].trim());
                    } else {
                        dictionary.put(splitedData[0], splitedData[1]);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error al abrir el fichero: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error al leer el fichero: " + e.getMessage());
        }
    }

    public String translate(String text) {
        return dictionary.getOrDefault(text, text);
    }

    public Locale getLocale() {
        return locale;
    }
}
