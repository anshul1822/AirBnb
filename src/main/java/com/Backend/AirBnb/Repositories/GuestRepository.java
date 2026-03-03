package com.Backend.AirBnb.Repositories;

import com.Backend.AirBnb.Dto.GuestDTO;
import com.Backend.AirBnb.Entities.GuestEntity;
import com.Backend.AirBnb.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<GuestEntity, Long> {
    List<GuestDTO> findByUser(UserEntity user);
}