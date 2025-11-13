package dev.aira.typesofencryption.controller;

import dev.aira.typesofencryption.util.AsymmetricEncryptionUtil;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/asymmetric")
public class AsymmetricController {

    @GetMapping("/public-key")
    public String getPublicKey() {
        return AsymmetricEncryptionUtil.getPublicKey();
    }

    @PostMapping("/encrypt")
    public String encrypt(@RequestBody String plainText) throws Exception {
        return AsymmetricEncryptionUtil.encrypt(plainText);
    }

    @PostMapping("/decrypt")
    public String decrypt(@RequestBody String encryptedText) throws Exception {
        return AsymmetricEncryptionUtil.decrypt(encryptedText);
    }
}
