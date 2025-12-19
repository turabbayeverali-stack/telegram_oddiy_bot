package org.example.inlinebuttonutil;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class InlineButton {

    public static InlineKeyboardMarkup menuButtons() {

        InlineKeyboardButton plusBtn = new InlineKeyboardButton();
        plusBtn.setText("Add Plus");
        plusBtn.setCallbackData("plus_callback");


        InlineKeyboardButton showPlusBtn = new InlineKeyboardButton();
        showPlusBtn.setText("ShowallPlus");
        showPlusBtn.setCallbackData("showallPlus"); //

        InlineKeyboardButton minusBtn = new InlineKeyboardButton();
        minusBtn.setText("Add Minus");
        minusBtn.setCallbackData("minus_callback");


        InlineKeyboardButton showMinusBtn = new InlineKeyboardButton();
        showMinusBtn.setText("ShowallMinus");
        showMinusBtn.setCallbackData("showallMinus"); //


        InlineKeyboardButton resultBtn = new InlineKeyboardButton();
        resultBtn.setText("Result");
        resultBtn.setCallbackData("result");


        List<List<InlineKeyboardButton>> rowList = new LinkedList<>();

        rowList.add(List.of(plusBtn));
        rowList.add(List.of(showPlusBtn));
        rowList.add(List.of(minusBtn));
        rowList.add(List.of(showMinusBtn));
        rowList.add(List.of(resultBtn));

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        inlineKeyboardMarkup.setKeyboard(rowList);

        return inlineKeyboardMarkup;
    }

}
