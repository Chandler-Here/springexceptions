package com.toman.springexceptions.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.toman.springexceptions.dto.ReqDto;
import com.toman.springexceptions.dto.ResDto;
import com.toman.springexceptions.service.RestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private RestService restService;

    @PostMapping
    public ResDto sendARequest(@Valid @RequestBody ReqDto reqDto){
        return restService.sendRequest(reqDto);
    }

    @GetMapping("/{id}")
    public ResDto getById(@PathVariable Long id){
        return restService.getUser(id);
    }
    
}
