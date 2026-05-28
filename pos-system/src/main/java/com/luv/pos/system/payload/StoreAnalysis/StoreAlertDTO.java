package com.luv.pos.system.payload.StoreAnalysis;

import com.luv.pos.system.payload.dto.BranchDTO;
import com.luv.pos.system.payload.dto.ProductDTO;
import com.luv.pos.system.payload.dto.RefundDTO;
import com.luv.pos.system.payload.dto.UserDTO;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class StoreAlertDTO {
    private List<ProductDTO> lowStockAlerts;
    private List<BranchDTO> noSalesToday;
    private List<RefundDTO> refundSpikeAlerts;
    private List<UserDTO> inactiveCashiers;
}

