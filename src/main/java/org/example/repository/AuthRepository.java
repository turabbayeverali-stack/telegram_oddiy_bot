package org.example.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entity.UserEntity;
import org.example.service.AuthService;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class AuthRepository {  private static AuthRepository authRepository;

    private List<UserEntity> userEntityList = new ArrayList<>();
    private final ObjectMapper mapper = new ObjectMapper();
    private final String FILE_NAME = "users.json";

    private AuthRepository() {}

    public static AuthRepository getInstance() {
        if (authRepository == null) {
            authRepository = new AuthRepository();
        }
        return authRepository;
    }

    public void saveuser(UserEntity user) {

        boolean exists = userEntityList.stream()
                .anyMatch(u -> u.getId().equals(user.getId()));

        if (!exists) {
            userEntityList.add(user);
            save();
        }
    }

    public void save() {
        try {
            mapper.writeValue(new File(FILE_NAME), userEntityList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Optional<UserEntity> getUserByid(Long id) {
        return userEntityList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public void load() {
        try {
            File file = new File(FILE_NAME);
            if (file.exists() && file.length() > 0) {
                userEntityList = mapper.readValue(file,
                        mapper.getTypeFactory().constructCollectionType(List.class, UserEntity.class));
            } else {
                userEntityList = new ArrayList<>();
            }
        } catch (Exception e) {
            System.err.println("Users yuklashda xato: " + e.getMessage());
            userEntityList = new ArrayList<>();
        }
    }
}


/*
    public void addUser(UserEntity entity) {
        List<UserEntity> list = getList();

        list.add(entity);
        saveList(list);

    }

    private void saveList(List<UserEntity> list) {

        try {
            FileOutputStream fileOutputStream = new FileOutputStream("users.txt");
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }


    private List<UserEntity> getList() {
        try {
            FileInputStream fileInputStream = new FileInputStream("users.txt");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            List<UserEntity> list = (List<UserEntity>) objectInputStream.readObject();
            objectInputStream.close();
            return list;
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return Collections.emptyList();
    }*/

