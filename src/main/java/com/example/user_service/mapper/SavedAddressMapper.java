package com.example.user_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.user_service.dto.SavedAddressRequest;
import com.example.user_service.dto.SavedAddressResponse;
import com.example.user_service.model.SavedAddress;
import com.example.user_service.model.User;

@Mapper(componentModel = "spring")
public interface SavedAddressMapper {
	public SavedAddressResponse mapToAddressResponse(SavedAddress address);
	
	@Mapping(target = "id", ignore = true)
    @Mapping(target = "user", source = "user")
	public SavedAddress mapToSavedAddress(User user, SavedAddressRequest request);
}
