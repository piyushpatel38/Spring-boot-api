package com.piyushhh.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
@RestController
public class Main1 {

    @GetMapping("/about")
    public Map<String,String>app(){
        return Map.of(
                "name", "Aman",
                "class", "B1",
                "Roll_No", "22BSE122"
        );

    }
}

