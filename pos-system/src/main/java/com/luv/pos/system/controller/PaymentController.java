package com.luv.pos.system.controller;

import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import com.luv.pos.system.domain.PaymentGateway;
import com.luv.pos.system.exception.UserException;
import com.luv.pos.system.modal.PaymentOrder;
import com.luv.pos.system.modal.User;
import com.luv.pos.system.payload.response.PaymentLinkResponse;
import com.luv.pos.system.service.PaymentService;
import com.luv.pos.system.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final UserService userService;


//    @PostMapping("/create")
//    public ResponseEntity<PaymentLinkResponse> createPaymentLink(
//            @RequestHeader("Authorization") String jwt,
//            @RequestParam Long planId,
//            @RequestParam PaymentGateway paymentMethod) throws UserException, RazorpayException, StripeException {
//
//
//            User user = userService.getUserFromJwtToken(jwt);
//
//
//
//            PaymentLinkResponse paymentLinkResponse =
//                    paymentService.initiatePayment(user, planId, paymentMethod);
//            return ResponseEntity.ok(paymentLinkResponse);
//
//
//    }



//    @PatchMapping("/proceed")
//    public ResponseEntity<Boolean> proceedPayment(
//            @RequestParam String paymentId,
//            @RequestParam String paymentLinkId) throws Exception {
//
//            PaymentOrder paymentOrder = paymentService.
//                    getPaymentOrderByPaymentId(paymentLinkId);
//            Boolean success = paymentService.ProceedPaymentOrder(
//                    paymentOrder,
//                    paymentId, paymentLinkId);
//            return ResponseEntity.ok(success);
//
//    }


}
