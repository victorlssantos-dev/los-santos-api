package projeto_1.Los.Santos.controller.Converter;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;
import projeto_1.Los.Santos.controller.dtos.EnderecoDTO;
import projeto_1.Los.Santos.controller.dtos.TelefoneDTO;
import projeto_1.Los.Santos.controller.dtos.UsuarioDTO;
import projeto_1.Los.Santos.infrastructure.entity.Endereco;
import projeto_1.Los.Santos.infrastructure.entity.Telefone;
import projeto_1.Los.Santos.infrastructure.entity.Usuario;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter

@Component
public class Converter {

    public Usuario paraUsuario(UsuarioDTO usuarioDTO) {
        return Usuario.builder()
                .nome(usuarioDTO.getNome())
                .senha(usuarioDTO.getSenha())
                .email(usuarioDTO.getEmail())
                .cpf(usuarioDTO.getCpf())
                .telefones(paraListaTelefone(usuarioDTO.getTelefones()))
                .enderecos(paraListaEndereco(usuarioDTO.getEnderecos()))
                .build();
    }

    public List<Telefone> paraListaTelefone(List<TelefoneDTO> telefoneDTOS) {
        if (telefoneDTOS == null) {
            return new ArrayList<>();
        }
    return telefoneDTOS.stream()
            .map(this::paraTelefone)
            .toList();

    }

    public Telefone paraTelefone(TelefoneDTO telefoneDTO) {
        return Telefone.builder()
                .numero(telefoneDTO.getNumero())
                .ddd(telefoneDTO.getDdd())
                .build();
    }

    public List<Endereco> paraListaEndereco(List<EnderecoDTO> enderecoDTOS) {
        if (enderecoDTOS == null) {
            return new ArrayList<>();
        }
        return enderecoDTOS.stream()
                .map(this::paraEndereco)
        .toList();
    }

    public Endereco paraEndereco(EnderecoDTO enderecoDTO) {

        return Endereco.builder()
                .cep(enderecoDTO.getCep())
                .numero(enderecoDTO.getNumero())
                .rua(enderecoDTO.getRua())
                .cidade(enderecoDTO.getCidade())
                .complemento(enderecoDTO.getComplemento())
                .estado(enderecoDTO.getEstado())
                .build();
    }

    public UsuarioDTO paraUsuarioDTO(Usuario usuario) {
        return UsuarioDTO.builder()
                .nome(usuario.getNome())
                .senha(usuario.getSenha())
                .email(usuario.getEmail())
                .cpf(usuario.getCpf())
                .telefones(paraListaTelefoneDTO(usuario.getTelefones()))
                .enderecos(paraListaEnderecoDTO(usuario.getEnderecos()))
                .build();
    }

    public List<TelefoneDTO> paraListaTelefoneDTO(List<Telefone> telefones) {
        if (telefones == null) {
            return new ArrayList<>();
        }
        return telefones.stream()
                .map(this::paraTelefoneDTO)
                .toList();

    }

    public TelefoneDTO paraTelefoneDTO(Telefone telefone) {
        return TelefoneDTO.builder()
                .numero(telefone.getNumero())
                .ddd(telefone.getDdd())
                .build();
    }

    public List<EnderecoDTO> paraListaEnderecoDTO(List<Endereco> enderecos) {
        if (enderecos == null) {
            return new ArrayList<>();
        }
        return enderecos.stream()
                .map(this::paraEndereco)
                .toList();
    }

    public EnderecoDTO paraEndereco(Endereco endereco) {

        return EnderecoDTO.builder()
                .cep(endereco.getCep())
                .numero(endereco.getNumero())
                .rua(endereco.getRua())
                .cidade(endereco.getCidade())
                .complemento(endereco.getComplemento())
                .estado(endereco.getEstado())
                .build();
    }
}
