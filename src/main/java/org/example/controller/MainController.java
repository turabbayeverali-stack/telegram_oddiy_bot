package org.example.controller;




import org.example.entity.PlusMinusEntity;
import org.example.enums.StepEnum;
import org.example.enums.TypeEnum;
import org.example.inlinebuttonutil.InlineButton;
import org.example.service.AuthService;
import org.example.service.PlusMinusService;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.User;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.example.inlinebuttonutil.InlineButton.menuButtons;

public class MainController {
    private static final PlusMinusService plusMinusService = new PlusMinusService();
    private static final AuthService authService = AuthService.getInstance();
    private static Map<Long, PlusMinusEntity> map = new HashMap<>();

    public static SendMessage sendMessageHandler(Message message) {
        Long chatId = message.getChatId();
        String text = message.getText();
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);

        if (text == null) return null;

        if (text.equals("/start")) {
            sendMessage.setText("Xush kelibsiz!");
            sendMessage.setReplyMarkup(InlineButton.menuButtons());
            authService.registration(message.getFrom(), chatId);
            return sendMessage;
        }


        if (map.containsKey(chatId)) {
            return createPlusMinus(message);
        }


        sendMessage.setText("Iltimos, menyudagi tugmalardan foydalaning.");
        return sendMessage;
    }

    public static SendMessage callbackHandler(CallbackQuery callbackQuery) {
        String data = callbackQuery.getData();
        Long chatId = callbackQuery.getMessage().getChatId();
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);

        if (data.equals("plus_callback")) {
            sendMessage.setText("Miqdorni kiriting (Masalan: 50000):");
            startProcess(chatId, TypeEnum.PLUS);
        }
        else if (data.equals("minus_callback")) {
            sendMessage.setText("Xarajat miqdorini kiriting:");
            startProcess(chatId, TypeEnum.MINUS);
        }
        else if (data.equalsIgnoreCase("showallPlus")) {
            sendMessage.setText(plusMinusService.getIncomelist(chatId));
        } else if (data.equalsIgnoreCase("showallMinus")) {
            sendMessage.setText(plusMinusService.getchqimlist(chatId));

        } else if (data.equalsIgnoreCase("Result")) {
            sendMessage.setText(plusMinusService.result(chatId));
        }

        else {
            sendMessage.setText("Noma'lum buyruq tanlandi.");
        }
        return sendMessage;
    }

    private static void startProcess(Long chatId, TypeEnum type) {
        PlusMinusEntity entity = new PlusMinusEntity();
        entity.setStepEnum(StepEnum.AMOUNT);
        entity.setId(UUID.randomUUID().toString());
        entity.setUserId(chatId);
        entity.setTypeEnum(type);
        map.put(chatId, entity);
    }

    public static SendMessage createPlusMinus(Message message) {
        Long chatId = message.getChatId();
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        PlusMinusEntity entity = map.get(chatId);


        if (entity.getStepEnum().equals(StepEnum.AMOUNT)) {
            try {
                double amount = Double.parseDouble(message.getText());
                entity.setAmount(amount);
                entity.setStepEnum(StepEnum.COMMENT);
                map.put(chatId, entity);
                sendMessage.setText("Endi izoh (comment) kiriting:");
            } catch (NumberFormatException e) {
                sendMessage.setText("Xato! Iltimos, faqat son kiriting (Masalan: 25000):");
            }
        }

        else if (entity.getStepEnum().equals(StepEnum.COMMENT)) {
            entity.setComment(message.getText());
            plusMinusService.createPlus(entity);
            map.remove(chatId);
            sendMessage.setText("Muvaffaqiyatli saqlandi! ✅");
            sendMessage.setReplyMarkup(InlineButton.menuButtons());
        }

        return sendMessage;
    }


}


