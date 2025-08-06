package com.example.AMQP;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class IndexController {

    private final MessageSender messageSender;

    @PostMapping("")
    public String send(@RequestParam String message){
        messageSender.sendMessage(message);
        return "message send successFully";
    }
}
