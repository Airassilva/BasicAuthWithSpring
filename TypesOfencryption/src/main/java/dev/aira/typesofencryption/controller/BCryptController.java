package dev.aira.typesofencryption.controller;

import dev.aira.typesofencryption.util.BCryptHashingUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bcrypthash")
public class BCryptController {

    @PostMapping("/hash-password")
    public String hashPassword(@RequestBody String plainPassword) {
        return BCryptHashingUtil.hashPassword(plainPassword);
    }

    @GetMapping("/verify-password")
    public boolean verifyPassword(String plainPassword, String hashedPassword) {
        return BCryptHashingUtil.verifyPassword(plainPassword, hashedPassword);
    }
}
