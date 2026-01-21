package com.seleniumexpress.user_service.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.seleniumexpress.user_service.entity.User;
import com.seleniumexpress.user_service.models.UserRequest;
import com.seleniumexpress.user_service.models.UserResponse;
import com.seleniumexpress.user_service.service.UserService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PutMapping;



//indica que esta classe e um controlador rest
@RestController
@RequestMapping("/api/v1")
public class UserController {

    //injeção de dependencia do UserService
    private UserService userService;

    //construtor para injetar o UserService
    public UserController(UserService userService){
        this.userService = userService;
    }

    //indica que isto vai ser um metodo post// a url deve ser um substantivo, representando um recurso, users, accounts etc
    @PostMapping("/users")
    //nome metodo = acao(nesse caso, criar)//indica que o corpo da requisicao vai ser mapeado para o objeto userRequest 
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest userRequest){

        //aqui dentro precisamos salvar o usuario no banco de dados
        User user = userService.saveUser(userRequest);
        UserResponse userResponse = new UserResponse(user.getId(), user.getName(), user.getEmail());
        return ResponseEntity.created(URI.create("/api/v1/users/" + user.getId())).body(userResponse);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {

        UserResponse userResponse = userService.getUserById(id);

        return ResponseEntity.status(HttpStatus.OK).body(userResponse);
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        
        List<UserResponse> userList = userService.getAllUsers();
        return ResponseEntity.status(HttpStatus.OK).body(userList);
    }

    @DeleteMapping("/users/{Id}")           //o pathvariable pega a variavel do deleteMapping
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){

        userService.deleteUserById(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/users/{Id}")
    public ResponseEntity<UserResponse> updateUser( @PathVariable Long id, @Valid @RequestBody UserRequest userRequest) {
        
        UserResponse userResponse = userService.updateUser(id, userRequest);
        return ResponseEntity.status(HttpStatus.OK).body(userResponse);
    }

    //tem o patch tambem, que atualiza parcialmente o usuario
}


