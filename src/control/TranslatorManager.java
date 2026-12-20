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
public class TranslatorManager {

    private Translator currentTranslator;
    private Map<String, Translator> translatorMap;

    public TranslatorManager() {
        loadTranslators();
        setDefaultTranslator();
    }

    public void setCurrentTranslator(String currentTranslator) {
        this.currentTranslator = translatorMap.get(currentTranslator);
    }

    public Translator[] getTranslatorArray() {
        return translatorMap.values().toArray(new Translator[0]);
    }

    public String[] getTranslatorArrayName() {
        return translatorMap.keySet().toArray(new String[0]);
    }

    private void loadTranslators() {
        translatorMap = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("./config/idioms.txt"))) {
            String line;
            String[] splitedData;
            while ((line = br.readLine()) != null) {
                splitedData = line.split("-");
                translatorMap.put(splitedData[0], new Translator(splitedData[1]));
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error al abrir el fichero: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error al leer el fichero: " + e.getMessage());
        }
    }

    public String translate(String text) {
        return currentTranslator.translate(text);
    }

    private void setDefaultTranslator() {
        this.currentTranslator = translatorMap.get("Espanol");
    }

    public Locale getLocale() {
        return currentTranslator.getLocale();
    }

}
