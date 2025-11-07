package service;

import repository.UserRepository;
import dto.LoginDTO;
import dto.TokenDTO;
import dto.UserRegisterDTO;
import entity.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private JwtService jwtService;

    // Método para Registrar um novo usuário
    public User registerUser(UserRegisterDTO registerDTO) {
        if (userRepository.findByEmail(registerDTO.getEmail()).isPresent()) {
            throw new RuntimeException("Erro: E-mail já cadastrado!");
        }

        User newUser = new User();
        newUser.setEmail(registerDTO.getEmail());
        newUser.setUsername(registerDTO.getUsername());
        newUser.setLocation(registerDTO.getLocation());
        // Criptografa a senha antes de salvar
        newUser.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        
        return userRepository.save(newUser);
    }
    
    // Método para Logar e gerar o Token
    public TokenDTO login(LoginDTO loginDTO) {
        // Autentica o usuário (Spring Security)
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword())
        );
        
        // Se autenticado, gera o token JWT
        User user = (User) authentication.getPrincipal();
        String token = jwtService.generateToken(user);
        
        return new TokenDTO(token);
    }

    // Método obrigatório do UserDetailsService (usado pelo Spring Security)
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com o e-mail: " + email));
    }
}