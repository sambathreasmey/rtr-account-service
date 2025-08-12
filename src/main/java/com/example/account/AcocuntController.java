package com.example.account;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AcocuntController {
    @GetMapping("/start")
    public String getCustomerPrivate() {
        return "Hello World";
    }
}
