package com.luv2code.springboot.demo.mycoolapp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {
    // expose "/" that return "Jack Quinn"

    @GetMapping("/")
    public String sayName() {
        return "Jack Quinn!";
    }

    // expose a new endpoint for "workout"

    @GetMapping("/FavoriteMovie")
    public String getFavoriteMovie() {
        return "my favorite moveie is The Dark Knight.";
    }

    // expose a new endpoint for "fortune"

    @GetMapping("/Music")
    public String getMusic() {
        return "my favorite music is rock.";
    }

}






