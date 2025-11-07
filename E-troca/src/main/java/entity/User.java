package entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Data
@NoArgsConstructor // Construtor sem argumentos (obrigatório pelo JPA)
@Entity // Marca a classe como uma tabela no banco
@Table(name = "users") // Nome da tabela no PostgreSQL
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String username;

    private String location;

    // Como o banco já preenche este campo, o JPA só precisa ler.
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // Relação 1:N com Posts
    @OneToMany(mappedBy = "creator", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Post> posts;


    // ==========================================================
    // IMPLEMENTAÇÃO UserDetails (MÉTODOS CHAVE PARA SPRING SECURITY)
    // ==========================================================

    // *** MÉTODO OBRIGATÓRIO PARA O SPRING SECURITY ENCONTRAR A SENHA ***
    @Override
    public String getPassword() {
        return password;
    }

    // Define as permissões (roles).
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Por padrão, todo usuário terá a ROLE_USER
        return Collections.singletonList((GrantedAuthority) () -> "ROLE_USER");
    }

    // O email é usado como nome de usuário para o login
    @Override
    public String getUsername() {
        return email;
    }

    // Os outros métodos de UserDetails, mantidos como true por padrão
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}