package org.example.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entity.PlusMinusEntity;
import org.example.service.PlusMinusService;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PlusMinusRepository {

    private static PlusMinusRepository plusMinusRepository;

    // Static o'rniga oddiy maydonlar
    private List<PlusMinusEntity> plusMinusEntityList = new ArrayList<>();
    private final ObjectMapper mapper = new ObjectMapper();
    private final String FILE_PATH = "plusminus.json";

    private PlusMinusRepository() {}

    public static PlusMinusRepository getInstance() {
        if (plusMinusRepository == null) {
            plusMinusRepository = new PlusMinusRepository();
        }
        return plusMinusRepository;
    }

    public PlusMinusEntity savePlusMinus(PlusMinusEntity plusMinusEntity) {
        if (plusMinusEntity != null) {
            plusMinusEntityList.add(plusMinusEntity);
            save();
        }
        return plusMinusEntity;
    }

    public List<PlusMinusEntity> getAllList() {
        return plusMinusEntityList;
    }

    private void save() { // static olib tashlandi
        try {
            mapper.writeValue(new File(FILE_PATH), plusMinusEntityList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void load() {
        try {
            File file = new File(FILE_PATH);
            // Fayl borligini va bo'sh emasligini tekshiramiz
            if (file.exists() && file.length() > 0) {
                // DIQQAT: plusMinusEntityList.getClass() O'RNIGA PlusMinusEntity.class
                plusMinusEntityList = mapper.readValue(file,
                        mapper.getTypeFactory().constructCollectionType(List.class, PlusMinusEntity.class));
            } else {
                plusMinusEntityList = new ArrayList<>();
            }
        } catch (Exception e) {
            System.err.println("PlusMinus yuklashda xato: " + e.getMessage());
            plusMinusEntityList = new ArrayList<>();
        }
    }
}
