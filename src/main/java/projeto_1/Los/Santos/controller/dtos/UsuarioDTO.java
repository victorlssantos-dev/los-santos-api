package projeto_1.Los.Santos.controller.dtos;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioDTO {
    private String nome;
    private String email;
    private String senha;
    private String cpf;
    private List<EnderecoDTO> enderecos;
    private List<TelefoneDTO> telefones;
}
