package com.healher.api.user;

import com.healher.api.common.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse create(UserRequest request) {
        User user = new User();
        apply(user, request);
        return UserResponse.from(userRepository.save(user));
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return userRepository.findAll().stream().map(UserResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public User findEntity(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        return UserResponse.from(findEntity(id));
    }

    public UserResponse update(Long id, UserRequest request) {
        User user = findEntity(id);
        apply(user, request);
        return UserResponse.from(user);
    }

    public void delete(Long id) {
        User user = findEntity(id);
        userRepository.delete(user);
    }

    private void apply(User user, UserRequest request) {
        user.setFullName(request.fullName());
        user.setEmail(request.email());
        user.setPhone(request.phone());
        user.setAge(request.age());
        user.setCity(request.city());
        user.setCommunity(request.community());
        user.setMedicalConcern(request.medicalConcern());
    }
}
