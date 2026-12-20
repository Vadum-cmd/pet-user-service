package com.example.user_service.repository;

import com.example.user_service.model.SavedAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SavedAddressRepository extends JpaRepository<SavedAddress, UUID> {
    List<SavedAddress> findAllByUserId(UUID userId);

    Optional<SavedAddress> findByIdAndUserId(UUID id, UUID userId);
}
