package com.dhkim.test.commerce.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SellerSignUpController {

    @PostMapping("/seller/signUp")
    public ResponseEntity<?> signUp() {
        return ResponseEntity.noContent().build();
    }
}
