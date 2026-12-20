package com.example.user_service.service;

import com.example.user_service.dto.RegisterUserRequest;
import com.example.user_service.dto.SavedAddressRequest;
import com.example.user_service.dto.SavedAddressResponse;
import com.example.user_service.dto.UpdateUserRequest;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.mapper.SavedAddressMapper;
import com.example.user_service.mapper.UserMapper;
import com.example.user_service.model.SavedAddress;
import com.example.user_service.model.User;
import com.example.user_service.model.UserStatus;
import com.example.user_service.repository.SavedAddressRepository;
import com.example.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final SavedAddressRepository savedAddressRepository;
    
    private final UserMapper userMapper;
    private final SavedAddressMapper addressMapper;

    @Transactional
    public UserResponse register(RegisterUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already in use");
        }
        if (userRepository.existsByPhone(request.phone())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number is already in use");
        }

        User user = userMapper.mapToUser(request);

        User savedUser = userRepository.save(user);
        return userMapper.mapToUserResponse(savedUser);
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(UUID id) {
        User user = findActiveUserOrThrow(id);
        return userMapper.mapToUserResponse(user);
    }

    @Transactional
    public UserResponse updateUser(UUID id, UpdateUserRequest request) {
        User user = findActiveUserOrThrow(id);

        if (!user.getPhone().equals(request.phone()) && userRepository.existsByPhone(request.phone())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number is already in use");
        }

        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setPhone(request.phone());

        User updatedUser = userRepository.save(user);
        return userMapper.mapToUserResponse(updatedUser);
    }

    @Transactional
    public void deleteUser(UUID id) {
        User user = findActiveUserOrThrow(id);
        user.setStatus(UserStatus.DELETED);
        userRepository.save(user);
    }

    @Transactional
    public SavedAddressResponse addAddress(UUID userId, SavedAddressRequest request) {
        User user = findActiveUserOrThrow(userId);

        SavedAddress address = addressMapper.mapToSavedAddress(user, request);

        SavedAddress savedAddress = savedAddressRepository.save(address);
        return addressMapper.mapToAddressResponse(savedAddress);
    }

    @Transactional(readOnly = true)
    public List<SavedAddressResponse> getUserAddresses(UUID userId) {
        findActiveUserOrThrow(userId);
        return savedAddressRepository.findAllByUserId(userId)
                .stream()
                .map(addressMapper::mapToAddressResponse)
                .toList();
    }

    @Transactional
    public void deleteAddress(UUID userId, UUID addressId) {
        findActiveUserOrThrow(userId);
        SavedAddress address = savedAddressRepository.findByIdAndUserId(addressId, userId)
        		.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Address not found"));

        savedAddressRepository.delete(address);
    }

    private User findActiveUserOrThrow(UUID id) {
        User user = userRepository.findById(id)
        		.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (user.getStatus() == UserStatus.DELETED) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User is deleted");
        }
        return user;
    }
}
