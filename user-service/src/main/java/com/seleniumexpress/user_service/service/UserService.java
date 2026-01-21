package com.seleniumexpress.user_service.service;

import java.util.ArrayList;
import java.util.List;

//import java.util.Optional;

import org.springframework.stereotype.Service;

import com.seleniumexpress.user_service.entity.User;
import com.seleniumexpress.user_service.exception.ResourceNotFoundException;
import com.seleniumexpress.user_service.models.UserRequest;
import com.seleniumexpress.user_service.models.UserResponse;
import com.seleniumexpress.user_service.repository.UserRepository;

@Service
//servico responsavel por gerenciar as operacoes relacionadas ao usuario
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User saveUser(UserRequest userRequest) {

        //cria um novo objeto User com os dados do UserRequest // usando a classe User
        User user = new User(userRequest.name(), userRequest.email());
        User savedUser = userRepository.save(user);
        return savedUser;
    }

    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        // Optional<User> data = userRepository.findById(id);
        // User user = null;
        // if(data.isPresent()){
        //     user = data.get();
        // } else{
        //     throw new ResourceNotFoundException("User not found with id: " + id);
        // }

        UserResponse userResponse = new UserResponse(user.getId(), user.getName(), user.getEmail());
        return userResponse;
    }

    public List<UserResponse> getAllUsers() {

        List<User> allUsers= userRepository.findAll();
        List<UserResponse> userResponseList = new ArrayList<>();

        for (User user : allUsers){
            userResponseList.add(new UserResponse(user.getId(), user.getName(), user.getEmail()));
        }
            return userResponseList;
    }

    public void deleteUserById(Long id) {

        userRepository.deleteById(id);

    }

    public UserResponse updateUser(Long id, UserRequest userRequest) {
        //esta anotaçao serve para todos os lugares com "userRepository", o user repository extende do JPA, entao ele herda todos os metodos crud,
        //mas la em si nao tem nada alem dos dados que ele recebe
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("user not found"));
        user.setName(userRequest.name());
        user.setEmail(userRequest.email());

        User savedUser = userRepository.save(user);

        return new UserResponse(savedUser.getId(), savedUser.getName(), savedUser.getEmail());
    }
}
