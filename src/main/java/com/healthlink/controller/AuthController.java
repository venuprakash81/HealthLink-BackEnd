package com.healthlink.controller;
import com.healthlink.service.AuthService;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService service;public AuthController(AuthService s){service=s;}
 @PostMapping("/register") public Map<String,Object> register(@RequestBody Map<String,Object> b){return service.register(b);}
 @PostMapping("/login") public Map<String,Object> login(@RequestBody Map<String,Object> b){return service.login(b);}
}
