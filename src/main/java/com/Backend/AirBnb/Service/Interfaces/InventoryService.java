package com.Backend.AirBnb.Service.Interfaces;

import com.Backend.AirBnb.Dto.HotelPriceDTO;
import com.Backend.AirBnb.Dto.HotelSearchRequest;
import com.Backend.AirBnb.Dto.InventoryDTO;
import com.Backend.AirBnb.Dto.UpdateInventoryRequestDTO;
import com.Backend.AirBnb.Entities.RoomEntity;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryService {
    void initializeRoomForAYear(RoomEntity room);

    void deleteAllInventories(RoomEntity room);

    Page<HotelPriceDTO> searchHotels(HotelSearchRequest hotelSearchRequest);

    List<InventoryDTO> getAllInventoryByRoom(Long roomId);

    void updateInventory(Long roomId, UpdateInventoryRequestDTO updateInventoryRequestDto);
}
