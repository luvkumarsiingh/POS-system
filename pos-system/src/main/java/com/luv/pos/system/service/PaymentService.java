package com.luv.pos.system.service;

import com.luv.pos.system.exception.PaymentException;
import com.luv.pos.system.exception.UserException;
import com.luv.pos.system.payload.dto.PaymentDTO;
import com.luv.pos.system.payload.request.PaymentInitiateRequest;
import com.luv.pos.system.payload.request.PaymentVerifyRequest;
import com.luv.pos.system.payload.response.PaymentInitiateResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentService {
    /**
     * Initiate a new payment (creates order with payment gateway)
     */
    PaymentInitiateResponse initiatePayment(PaymentInitiateRequest request) throws PaymentException;

    /**
     * Verify payment after gateway callback
     */
    PaymentDTO verifyPayment(PaymentVerifyRequest request) throws PaymentException;


    /**
     * Get all payments (admin)
     */
    Page<PaymentDTO> getAllPayments(Pageable pageable) throws UserException;




}
