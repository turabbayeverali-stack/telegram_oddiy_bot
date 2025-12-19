package org.example.service;

import org.example.entity.UserEntity;
import org.example.repository.AuthRepository;
import org.telegram.telegrambots.meta.api.objects.User;

import java.util.Optional;

public class AuthService {
    private static AuthService  authService;
    private AuthService (){}

    public static AuthService  getInstance(){
        if(authService==null){
            authService = new AuthService() ;
        }
        return authService;
    }

    private final AuthRepository authRepository = AuthRepository.getInstance();

    public void registration(User user, Long id){
        Optional<UserEntity> optionalUserEntity  = authRepository.getUserByid(id);
        if(optionalUserEntity.isPresent()) return;

        UserEntity user1 = new UserEntity();
        user1.setId(id);
        user1.setFullName(user.getFirstName() + " "  + user.getLastName());
        user1.setUserName(user.getUserName());
        authRepository.saveuser(user1);
    }

}
