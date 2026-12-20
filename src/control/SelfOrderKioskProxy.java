/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;
import java.util.Locale;
import sienens.SelfOrderKiosk;

/**
 *
 * @author 2005m
 */
public class SelfOrderKioskProxy {

    private SelfOrderKiosk kiosk;
    private TranslatorManager translator;

    public SelfOrderKioskProxy(TranslatorManager translator) {
        kiosk = new SelfOrderKiosk();
        this.translator = translator;
    }

    public void setOperation(char optionNumber, String text) {
        kiosk.setOption(optionNumber, translator.translate(text));
    }

    public void setTitle(String title) {
        kiosk.setTitle(translator.translate(title));
    }
    
    public void setTitle(String titleKey, LocalDateTime start) {
    LocalDateTime end = start.plusHours(1);
    String formattedDate = start.toLocalDate().format(
            DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(translator.getLocale()));
    DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("HH:mm");
    String title = translator.translate(titleKey)
            .replace("%DATE%", formattedDate)
            .replace("%START%", start.toLocalTime().format(timeFmt))
            .replace("%END%", end.toLocalTime().format(timeFmt));
    kiosk.setTitle(title);
}

    public void setDescription(String description) {
        kiosk.setDescription(translator.translate(description));
    }

    public char waitEvent(int time) {
        return kiosk.waitEvent(time);
    }

    public long getCardNumber() {
        return kiosk.getCardNumber();
    }

    public void print(List<String> ticket) {
        kiosk.print(ticket);
    }

    public void setMode(int mode) {
        kiosk.setMode(mode);
    }

    public String[] getTranslatorName() {
        return translator.getTranslatorArrayName();
    }

    public void clearScreen() {
        setTitle(null);
        for (int i = 'A'; i < 'U'; i++) {
            setOperation((char) i, null);
        }
    }

    public void setCurrentTranslator(String currentTranslator) {
        translator.setCurrentTranslator(currentTranslator);
    }
}
