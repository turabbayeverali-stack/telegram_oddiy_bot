package org.example.service;


import org.example.entity.PlusMinusEntity;
import org.example.enums.TypeEnum;
import org.example.repository.PlusMinusRepository;


import java.util.List;

public class PlusMinusService {
    private static PlusMinusRepository plusMinusRepository = PlusMinusRepository.getInstance();


    public void createPlus(PlusMinusEntity plusMinusEntity) {
        if (plusMinusEntity != null) {
            plusMinusRepository.savePlusMinus(plusMinusEntity);
        }
    }

    public String getIncomelist(Long chatId) {
        List<PlusMinusEntity> allList = plusMinusRepository.getAllList();


        if (allList == null || allList.isEmpty()) {
            return "Hali hech qanday kirimlar mavjud emas 📭";
        }

        StringBuilder builder = new StringBuilder();
        boolean found = false;

        for (PlusMinusEntity entity : allList) {
            if (entity.getUserId() != null && entity.getUserId().equals(chatId) &&
                    entity.getTypeEnum() == TypeEnum.PLUS) {


                builder.append("💰 Summa: ").append(entity.getAmount()).append(" so'm\n");
                builder.append("📝 Izoh: ").append(entity.getComment()).append("\n");
                builder.append("---------------------------\n"); // Ajratib turish uchun
                found = true;
            }
        }

        if (!found) {
            return "Sizda hali kirimlar (plus) mavjud emas 📭";
        }

        return builder.toString();
    }

    public  String getchqimlist(Long chatId) {

        List<PlusMinusEntity> allList = plusMinusRepository.getAllList();

        StringBuilder builder = new StringBuilder("--------- Ro'yxat --------\n");
        boolean found = false;

        if (allList != null) {
            for (PlusMinusEntity entity : allList) {
                if (entity.getUserId().equals(chatId) &&entity.getTypeEnum().equals(TypeEnum.MINUS)) {
                    builder.append(entity.getAmount()).append(" | ").append(entity.getComment()).append("\n");
                    found = true;
                }
            }
        }

        if (!found) return "Sizda hali ma'lumotlar yo'q 📭";

        builder.append("----------------");
        return builder.toString();

    }

    public  String result(Long chatId) {
        List<PlusMinusEntity> allList = plusMinusRepository.getAllList();
        double krim = 0;
        double chqim = 0;

        StringBuilder builder =new StringBuilder();

        for (PlusMinusEntity plusMinusEntity:allList) {
            if (plusMinusEntity.getUserId().equals(chatId)) {
                if (plusMinusEntity.getTypeEnum().equals(TypeEnum.PLUS)) {
                    krim += plusMinusEntity.getAmount();
                } else if (plusMinusEntity.getTypeEnum().equals(TypeEnum.MINUS)) {
                    chqim += plusMinusEntity.getAmount();
                }

            }
        }
            builder.append("📊 ----------- // BALANISINGIZ // ----------- \n\n");
            builder.append("💰 Umumiy kirim: ").append(krim).append(" so'm\n");
            builder.append("💸 Umumiy chiqim: ").append(chqim).append(" so'm\n");
            builder.append("------------------------------------\n");
            builder.append("📉 Qoldiq : ").append(krim - chqim).append(" so'm\n\n");
            builder.append("-------------------------------------");
        return builder.toString();
    }
}
