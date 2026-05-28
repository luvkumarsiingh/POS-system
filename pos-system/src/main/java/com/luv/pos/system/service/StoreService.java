package com.luv.pos.system.service;


import com.luv.pos.system.domain.StoreStatus;
import com.luv.pos.system.exception.ResourceNotFoundException;
import com.luv.pos.system.exception.UserException;
import com.luv.pos.system.modal.Store;
import com.luv.pos.system.modal.User;
import com.luv.pos.system.payload.dto.StoreDTO;
import com.luv.pos.system.payload.dto.UserDTO;

import java.util.List;

public interface StoreService {
    StoreDTO createStore(StoreDTO storeDto, User user);
    StoreDTO getStoreById(Long id) throws ResourceNotFoundException;
    List<StoreDTO> getAllStores(StoreStatus status);
    Store getStoreByAdminId() throws UserException;
    StoreDTO getStoreByEmployee() throws UserException;
    StoreDTO updateStore(Long id, StoreDTO storeDto) throws ResourceNotFoundException, UserException;
    void deleteStore() throws ResourceNotFoundException, UserException;
    UserDTO addEmployee(Long id, UserDTO userDto) throws UserException;
    List<UserDTO> getEmployeesByStore(Long storeId) throws UserException;

    StoreDTO moderateStore(Long storeId, StoreStatus action) throws ResourceNotFoundException;

}

