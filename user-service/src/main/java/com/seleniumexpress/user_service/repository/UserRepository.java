package com.seleniumexpress.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.seleniumexpress.user_service.entity.User;

//repositorio responsavel por interagir com o banco de dados para operacoes relacionadas ao usuario // extende JpaRepository para fornecer metodos CRUD predefinidos
//User e a entidade gerenciada, Integer e o tipo do ID da entidade
public interface UserRepository extends JpaRepository<User, Long>{

}
