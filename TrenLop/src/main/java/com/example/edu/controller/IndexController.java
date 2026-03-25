package com.example.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller// để cl là một bean nơi tiếp nhận và xử lý request
public class IndexController {

    @GetMapping
    public String home() {
        return "index";
    }

    @GetMapping("/sum")
    public String calculate(@RequestParam int a, @RequestParam int b, Model model) {
        // nhận vào và xử lý
        int s = a + b;
        // trả ra giao diện
        // khai báo 1 bean sẵn là Model tiêm vào tham số
        model.addAttribute("s", s);
        return "result";
    }

//    @GetMapping("/sum")
//    public String calculate(@RequestParam int a, @RequestParam int b, Model model){
//        // Nhâ tham sô gửi trên đường dẫn
//        int s = a+b;
//        // trả về cho giao diện
//        model.addAttribute("s", s);
//        return "result";
//    }
}
