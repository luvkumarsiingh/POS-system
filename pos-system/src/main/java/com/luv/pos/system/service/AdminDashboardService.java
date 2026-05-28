package com.luv.pos.system.service;



import com.luv.pos.system.payload.AdminAnalysis.DashboardSummaryDTO;
import com.luv.pos.system.payload.AdminAnalysis.StoreRegistrationStatDTO;
import com.luv.pos.system.payload.AdminAnalysis.StoreStatusDistributionDTO;


import java.util.List;

public interface AdminDashboardService {

    DashboardSummaryDTO getDashboardSummary();

    List<StoreRegistrationStatDTO> getLast7DayRegistrationStats();

    StoreStatusDistributionDTO getStoreStatusDistribution();
}
