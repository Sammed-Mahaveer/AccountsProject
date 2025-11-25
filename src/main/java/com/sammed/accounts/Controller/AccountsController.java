package com.sammed.accounts.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountsController {

    @GetMapping("/demo")
    public String demo(){
        return "Shree Aadinath Prasan, Shree Parshwanath Prasan, Shree Munisuvratanath Prasan, " +
                "Shree Padmavati devi Prasan, Shree Saraswati Prasan";
    }
}
