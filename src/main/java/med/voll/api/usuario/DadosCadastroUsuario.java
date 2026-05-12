package med.voll.api.usuario;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroUsuario(

        @NotBlank(message = "Login é Obrigatório!!!")
        String login,
        @NotBlank(message = "Login é Obrigatório!!!")
        String senha
) {


}
