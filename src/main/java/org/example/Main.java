package org.example;

import org.example.repository.AuthRepository;
import org.example.repository.PlusMinusRepository;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;


public class Main {
    static void main() {
        AuthRepository.getInstance().load();
        PlusMinusRepository.getInstance().load();
        try {
            TelegramBotsApi telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);
            telegramBotsApi.registerBot(MyBot.getInstance());
        }catch (TelegramApiException e){
            e.printStackTrace();
        }
    }
}
