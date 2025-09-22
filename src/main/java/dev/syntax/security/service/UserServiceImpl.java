package dev.syntax.security.service;

import dev.syntax.security.model.User;
import dev.syntax.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
//
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public void createUser(User user) {
        System.out.println(" createUser 시작");
            // 패스워드 인코딩 처리
            String encodedPassword = passwordEncoder.encode(user.getPassword());
            user.encodePassword(encodedPassword);

            userRepository.save(user);
    }

    public Optional<User> getUser(String name) {
        return userRepository.findByUsername(name);
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }
}
