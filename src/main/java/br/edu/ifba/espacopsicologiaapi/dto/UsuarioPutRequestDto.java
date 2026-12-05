package br.edu.ifba.espacopsicologiaapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioPutRequestDto {

    @JsonProperty(value = "id")
    @NotNull(message = "O ID é obrigatório para atualização!")
    private Long id;

    @JsonProperty(value = "nome")
    @NotNull(message = "O nome é obrigatório!")
    @NotBlank(message = "O nome não pode ser vazio!")
    @Size(min = 3, max = 150, message = "O nome precisa ter entre 3 e 150 caracteres!")
    private String nome;

    @JsonProperty(value = "email")
    @NotNull(message = "O e-mail é obrigatório!")
    @NotBlank(message = "O e-mail não pode ser vazio!")
    @Email(message = "E-mail inválido!")
    private String email;

    @JsonProperty(value = "senha")
    @NotNull(message = "A senha é obrigatória!")
    @NotBlank(message = "A senha não pode ser vazia!")
    @Size(min = 6, max = 100, message = "A senha precisa ter no mínimo 6 caracteres!")
    private String senha;

    @JsonProperty(value = "status")
    private String status;
}