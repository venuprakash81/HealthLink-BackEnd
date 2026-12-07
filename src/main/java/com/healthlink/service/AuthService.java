package com.healthlink.service;
import com.healthlink.entity.AppUser; import com.healthlink.repository.AppUserRepository;
import org.springframework.stereotype.Service; import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.*;
@Service
public class AuthService {
 private final AppUserRepository repo; private final PasswordEncoder encoder;
 public AuthService(AppUserRepository r,PasswordEncoder e){repo=r;encoder=e;}
 public Map<String,Object> register(Map<String,Object> body){
  String name=str(body,"name"),email=str(body,"email").toLowerCase(),password=str(body,"password");
  if(name.isBlank()||email.isBlank()||password.length()<6)throw new IllegalArgumentException("Name, valid email and password (minimum 6 characters) are required.");
  if(repo.findByEmailIgnoreCase(email).isPresent())throw new IllegalArgumentException("Email is already registered.");
  AppUser u=new AppUser();u.setName(name);u.setEmail(email);u.setPhone(str(body,"phone"));u.setRole(str(body,"role").isBlank()?"PATIENT":str(body,"role").toUpperCase());u.setPassword(encoder.encode(password));return safe(repo.save(u));
 }
 public Map<String,Object> login(Map<String,Object> body){
  String email=str(body,"email");AppUser u=repo.findByEmailIgnoreCase(email).orElseThrow(()->new IllegalArgumentException("Invalid email or password."));
  if(!encoder.matches(str(body,"password"),u.getPassword()))throw new IllegalArgumentException("Invalid email or password.");return safe(u);
 }
 private String str(Map<String,Object> m,String k){return Objects.toString(m.get(k),"").trim();}
 private Map<String,Object> safe(AppUser u){Map<String,Object> m=new LinkedHashMap<>();m.put("id",u.getId());m.put("name",u.getName());m.put("email",u.getEmail());m.put("phone",u.getPhone());m.put("role",u.getRole());return m;}
}
