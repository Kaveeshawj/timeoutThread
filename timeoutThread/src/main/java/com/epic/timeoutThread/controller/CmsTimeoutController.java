package com.epic.timeoutThread.controller;

import com.epic.timeoutThread.dto.CardPaymentRequestDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/cms")
public class CmsTimeoutController {

    @PostMapping("/timeout")
        public String timeoutThread(@RequestBody CardPaymentRequestDto cardPaymentRequestDto) {
            try {
                log.info("Timeout for 10s.....");
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Delay Complete!";
        }
}


/**
 * //POST http://localhost:8085/timeout/api/cms/timeout
 */
