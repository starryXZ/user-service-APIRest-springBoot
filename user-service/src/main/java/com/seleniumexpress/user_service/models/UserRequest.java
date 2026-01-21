package com.seleniumexpress.user_service.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

//record e uma forma concisa de criar classes imutaveis que armazenam dados
//o @notblank vem da extensao validation
public record UserRequest(@NotBlank(message = "name should not be blank") String name,
                          @Email @NotBlank String email) {

}
