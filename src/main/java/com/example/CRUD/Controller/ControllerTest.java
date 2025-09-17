package com.example.CRUD.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerTest {

   @Value("${profile}")
   private String msg ;


   @GetMapping("/")
    public String home(){

    return "Profile Name : "+msg ;

   }




}
