//package com.piyush.demo;
//
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//
//@RestController
//public class HelloController {
//
//    @GetMapping("/about")
//    public String about() {
//        return "Name: Piyush, City: Sonbhadra, Role: Software Tester, College: GLA University";
//    }
//}



package com.piyush.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/about")
    public Map<String, String> about() {

        return Map.of(
                "name", "Piyush",
                "city", "Sonbhadra",
                "role", "Software Tester",
                "college", "GLA University"
        );
    }
}