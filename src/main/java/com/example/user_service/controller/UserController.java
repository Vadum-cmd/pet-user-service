package com.example.user_service.controller;

import com.example.user_service.dto.RegisterUserRequest;
import com.example.user_service.dto.SavedAddressRequest;
import com.example.user_service.dto.SavedAddressResponse;
import com.example.user_service.dto.UpdateUserRequest;
import com.example.user_service.dto.UserResponse;
import com.example.user_service.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @Operation(summary = "Creates new user", description = "Data must be valid")
    @ApiResponse(responseCode = "400", description = "Invalid request body")
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterUserRequest request) {
    	log.info("POST /api/users/register");
        UserResponse response = userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Gets user by ID", description = "User must exist")
    @ApiResponse(responseCode = "404", description = "User not found")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable("id") UUID id) {
    	log.debug("GET /api/users/{}", id);
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @Operation(summary = "Updates user data", description = "User must exist")
    @ApiResponses(value = {
    		@ApiResponse(responseCode = "400", description = "Invalid request body"),
    		@ApiResponse(responseCode = "404", description = "User not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable("id") UUID id, @Valid @RequestBody UpdateUserRequest request) {
    	log.info("PUT /api/users/{}", id);
        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    @Operation(summary = "Sets user status to DELETED", description = "User must exist")
    @ApiResponse(responseCode = "404", description = "User not found")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") UUID id) {
    	log.info("DELETE /api/users/{}", id);
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Creates new address", description = "Data must be valid")
    @ApiResponses(value = {
    		@ApiResponse(responseCode = "400", description = "Invalid Address data"),
    		@ApiResponse(responseCode = "404", description = "User not found")
    })
    @PostMapping("/{id}/addresses")
    public ResponseEntity<SavedAddressResponse> addAddress(@PathVariable("id") UUID id, @Valid @RequestBody SavedAddressRequest request) {
    	log.info("POST /api/users/{}/addresses", id);
        SavedAddressResponse response = userService.addAddress(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Gets user's address by user ID", description = "User must exist")
    @ApiResponse(responseCode = "404", description = "User not found")
    @GetMapping("/{id}/addresses")
    public ResponseEntity<List<SavedAddressResponse>> getUserAddresses(@PathVariable("id") UUID id) {
    	log.debug("GET /api/users/{}/addresses", id);
        return ResponseEntity.ok(userService.getUserAddresses(id));
    }

    @Operation(summary = "Deletes user's address by user ID", description = "User and Address must exist")
    @ApiResponse(responseCode = "404", description = "User or Address not found")
    @DeleteMapping("/{id}/addresses/{addressId}")
    public ResponseEntity<Void> deleteAddress(@PathVariable("id") UUID id, @PathVariable("addressId") UUID addressId) {
    	log.info("DELETE /api/users/{}/addresses/{}", id, addressId);
        userService.deleteAddress(id, addressId);
        return ResponseEntity.noContent().build();
    }
}
