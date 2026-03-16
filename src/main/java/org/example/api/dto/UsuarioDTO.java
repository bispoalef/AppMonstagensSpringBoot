package org.example.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

public enum UsuarioDTO {;

    // --- CONTRATOS DE VALIDAÇÃO ---
    protected interface NomeCompleto {
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 150)
        String getNomeCompleto();
    }

    protected interface EmailStr {
        @NotBlank
        @Email(message = "Formato de e-mail inválido")
        @Size(max = 150)
        String getEmail();
    }

    protected interface CpfCnpj {
        @Size(max = 20)
        String getCpfCnpj();
    }

    protected interface Telefone {
        @Size(max = 20)
        String getTelefone();
    }

    protected interface TipoPerfil {
        @NotBlank
        @Size(max = 20)
        String getTipoPerfil();
    }

    // --- REQUESTS (Entrada de Dados) ---
    public enum Request {;

        @Data
        private static class Base implements NomeCompleto, EmailStr, CpfCnpj, Telefone, TipoPerfil {
            private String nomeCompleto;
            private String email;
            private String cpfCnpj;
            private String telefone;
            private String tipoPerfil;
        }

        @Data
        @EqualsAndHashCode(callSuper = true)
        public static class Cadastro extends Base {}

        // Exemplo: Na atualização, não deixamos o usuário mudar o email e tipoPerfil
        @Data
        public static class Atualizacao implements NomeCompleto, Telefone {
            private String nomeCompleto;
            private String telefone;
        }
    }

    // --- RESPONSES (Saída de Dados / Projections) ---
    public enum Response {;

        public interface Buscar {
            Long getId();
            String getNomeCompleto();
            String getEmail();
            String getTipoPerfil();
            String getTelefone();
        }
    }
}