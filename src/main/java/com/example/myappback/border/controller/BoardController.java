package com.example.myappback.border.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/board")
public class BoardController {

    @GetMapping
    public ResponseEntity<?> getBoards() {
        return null;
    }

    @PostMapping
    public ResponseEntity<?> createBoard() {
        return null;
    }

}
