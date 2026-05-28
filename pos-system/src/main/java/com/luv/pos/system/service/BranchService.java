package com.luv.pos.system.service;


import com.luv.pos.system.exception.ResourceNotFoundException;
import com.luv.pos.system.exception.UserException;
import com.luv.pos.system.modal.User;
import com.luv.pos.system.payload.dto.BranchDTO;
import com.luv.pos.system.payload.dto.UserDTO;

import java.util.List;

public interface BranchService {
    BranchDTO createBranch(BranchDTO branchDto, User user);
    BranchDTO getBranchById(Long id);
    List<BranchDTO> getAllBranchesByStoreId(Long storeId) throws UserException;
    BranchDTO updateBranch(Long id, BranchDTO branchDto, User user) throws Exception;

    void deleteBranch(Long id);
}

