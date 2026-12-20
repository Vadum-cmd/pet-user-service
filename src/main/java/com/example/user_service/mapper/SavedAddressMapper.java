package com.example.user_service.mapper;

import org.springframework.stereotype.Component;

import com.example.user_service.dto.SavedAddressRequest;
import com.example.user_service.dto.SavedAddressResponse;
import com.example.user_service.model.SavedAddress;
import com.example.user_service.model.User;

@Component
public class SavedAddressMapper {
	public SavedAddressResponse mapToAddressResponse(SavedAddress address) {
        return new SavedAddressResponse(
                address.getId(),
                address.getLabel(),
                address.getAddressText(),
                address.getCoordinates()
        );
    }
	
	public SavedAddress mapToSavedAddress(User user, SavedAddressRequest request) {
		return SavedAddress.builder()
                .user(user)
                .label(request.label())
                .addressText(request.addressText())
                .coordinates(request.coordinates())
                .build();
	}
}
