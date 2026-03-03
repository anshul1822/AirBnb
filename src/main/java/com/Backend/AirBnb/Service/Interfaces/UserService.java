package com.Backend.AirBnb.Service.Interfaces;

import com.Backend.AirBnb.Dto.ProfileUpdateRequestDTO;
import com.Backend.AirBnb.Dto.UserDTO;
import com.Backend.AirBnb.Entities.UserEntity;

public interface UserService {
    UserEntity getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDTO profileUpdateRequestDto);

    UserDTO getMyProfile();
}
