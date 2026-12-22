package com.demo.showbooker.service;

import com.demo.showbooker.dto.AuthResponse;
import com.demo.showbooker.dto.LoginRequest;
import com.demo.showbooker.dto.UserRequest;
import com.demo.showbooker.entity.User;
import com.demo.showbooker.exception.ConflictException;
import com.demo.showbooker.exception.NotFoundException;
import com.demo.showbooker.repository.UserRepository;
import com.demo.showbooker.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public User register(UserRequest request) {
        String email = request.getEmail().toLowerCase().trim();
        String name = request.getName().trim();
        String phoneNumber = request.getPhone() == null ? null : request.getPhone().trim();

        if (userRepository.existsByEmail(email)) {
            throw new ConflictException("Email already exists: " + email);
        }

        User user = User.builder()
                .name(name)
                .email(email)
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(phoneNumber)
                .build();

        return userRepository.save(user);
    }

    /** Returns token + user details in one object; the user is fetched only once. */
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail().toLowerCase().trim())
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        return new AuthResponse(token, user.getId(), user.getEmail(), user.getRole());
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    }

    public Page<User> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }
}
