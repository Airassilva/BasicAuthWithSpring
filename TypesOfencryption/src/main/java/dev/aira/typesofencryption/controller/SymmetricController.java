package dev.aira.typesofencryption.controller;

import dev.aira.typesofencryption.util.SymmetricEncryptionUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/symmetric")
public class SymmetricController {

    @PostMapping("/encrypt")
    public String encrypt(@RequestBody String plainText) throws Exception {
        return SymmetricEncryptionUtil.encrypt(plainText);
    }

    @PostMapping("/decrypt")
    public String decrypt(@RequestBody String encryptedText) throws Exception {
        return SymmetricEncryptionUtil.decrypt(encryptedText);
    }
}
