package com.example.mock.controller;

import com.example.mock.model.RequestDTO;
import com.example.mock.model.ResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.Random;


@RestController
public class MainController {
    private static final Random RANDOM = new Random();

    private Logger log = LoggerFactory.getLogger(MainController.class);
    private ObjectMapper mapper = new ObjectMapper();

    @PostMapping(
            value = "/info/postBalances",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Object postBalances(@RequestBody RequestDTO requestDTO) {
        ResponseDTO responseDTO = new ResponseDTO();

        try {
            char firstDigit = requestDTO.getClientId().charAt(0);
            long maxLimit;
            String currency;

            if (firstDigit == '8') {
                maxLimit = 2000;
                currency = "US";
            } else if (firstDigit == '9') {
                maxLimit = 1000;
                currency = "EU";
            } else {
                maxLimit = 10000;
                currency = "RUB";
            }

            long balance = RANDOM.nextLong(maxLimit + 1);

            responseDTO.setRqUID(requestDTO.getRqUID());
            responseDTO.setClientId(requestDTO.getClientId());
            responseDTO.setAccount(requestDTO.getAccount());
            responseDTO.setCurrency(currency);
            responseDTO.setBalance(new BigDecimal(balance));
            responseDTO.setMaxLimit(new BigDecimal(maxLimit));

            long waitingTimeMs = RANDOM.nextLong(1000, 2000 + 1);
            Thread.sleep(waitingTimeMs);

            log.error("********** RequestDTO **********" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(requestDTO));
            log.error("********** ResponseDTO **********" + mapper.writerWithDefaultPrettyPrinter().writeValueAsString(responseDTO));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }

        return responseDTO;
    }
}
