package com.dhkim.test.commerce.command;

public record CreateSellerCommand(
        String email,
        String username,
        String password
) {
}
