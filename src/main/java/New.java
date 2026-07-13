package com.piyush.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class New {

    @GetMapping("/app")
        public Map<String, String> app() {

            return Map.of(
                    "name", "Piyush",
                    "class", "A1",
                    "Roll_No", "23"

            );
        }

}