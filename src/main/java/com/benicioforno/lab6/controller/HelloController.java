package com.benicioforno.lab6.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/helloWorld")
public class HelloController {

  @GetMapping("/message")
  public String helloWorld() {
    return "Olá, Mundo do SCM ADS Osório.";
  }
}
