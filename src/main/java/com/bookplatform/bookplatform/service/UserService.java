package com.bookplatform.bookplatform.service;
import com.bookplatform.bookplatform.entity.User;
import com.bookplatform.bookplatform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.bookplatform.bookplatform.dto.ProfileRequest;
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public User registerUser(User user) {

        if(userRepository.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");

        return userRepository.save(user);
    }
    public String login(String email, String password) {

        User user = userRepository.findByEmail(email);

        if(user == null) {
            throw new RuntimeException("User not found");
        }

        if(!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtService.generateToken(user.getEmail());
    }
    public User getProfile(String email) {

        return userRepository.findByEmail(email);
    }
    public User updateProfile(
        String email,
        ProfileRequest request
    ) {

        User user =
                userRepository.findByEmail(email);

        user.setUsername(request.username);
        user.setBio(request.bio);
        user.setFavoriteGenre(request.favoriteGenre);
        user.setProfilePicture(request.profilePicture);

        return userRepository.save(user);
    }
    
}
