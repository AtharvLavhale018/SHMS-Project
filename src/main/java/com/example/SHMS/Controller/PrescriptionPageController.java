package com.example.SHMS.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import ch.qos.logback.core.model.Model;

@Controller
public class PrescriptionPageController {

    @GetMapping("/prescriptionPage")
    public String showPrescriptionPage() {
        return "prescription"; 
    }
}
