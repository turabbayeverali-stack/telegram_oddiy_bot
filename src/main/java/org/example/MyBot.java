package org.example;


import org.example.controller.MainController;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendLocation;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MyBot extends TelegramLongPollingBot {

    private static MyBot myBot;
    private MyBot(){}

    public static MyBot getInstance(){
        if(myBot==null){
            myBot = new MyBot();
        }
        return myBot;
    }


    @Override
    public void onUpdateReceived(Update update) {
        if(update.hasMessage()){

            Message message = update.getMessage();
            if(message.hasText()){
                SendMessage sendMessage = MainController.sendMessageHandler(message);

                send(sendMessage);
            }
        } else if (update.hasCallbackQuery()) {
            CallbackQuery callbackQuery = update.getCallbackQuery();
            SendMessage sendMessage = MainController.callbackHandler(callbackQuery);
            send(sendMessage);

        }
    }









    @Override
    public String getBotUsername() {
        return "hisob_kitob_g59_bot";
    }

    @Override
    public String getBotToken(){
        return "8467480819:AAG4bNCYKB5DDGb1Pro0BbsLY42__aJJ5Og";
    }

    public void send(Object object) {
        try {
            if (object instanceof SendMessage sendMessage) {
                execute(sendMessage);
            } else if (object instanceof SendLocation s) {
                execute(s);
            } else if (object instanceof EditMessageReplyMarkup e)
                execute(e);

        }catch (TelegramApiException e){
            e.printStackTrace();
    }

    }
}
