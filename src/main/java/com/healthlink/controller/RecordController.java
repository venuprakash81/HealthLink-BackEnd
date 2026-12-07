package com.healthlink.controller;
import com.healthlink.service.RecordService;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api")
public class RecordController {
 private final RecordService service;public RecordController(RecordService s){service=s;}
 @GetMapping("/{type}") public List<Map<String,Object>> list(@PathVariable String type){return service.list(type);}
 @PostMapping("/{type}") public Map<String,Object> create(@PathVariable String type,@RequestBody Map<String,Object> body){return service.create(type,body);}
 @PutMapping("/{type}/{id}") public Map<String,Object> update(@PathVariable String type,@PathVariable Long id,@RequestBody Map<String,Object> body){return service.update(type,id,body);}
 @DeleteMapping("/{type}/{id}") public Map<String,String> delete(@PathVariable String type,@PathVariable Long id){service.delete(type,id);return Map.of("message","Deleted successfully");}
 @PostMapping("/assistant") public Map<String,String> assistant(@RequestBody Map<String,String> body){String q=body.getOrDefault("question","");return Map.of("answer","Health information for: "+q+"\n\nThis demo assistant does not connect to an AI model and cannot diagnose conditions. For personal medical advice, consult a qualified healthcare professional. Seek urgent care for severe or rapidly worsening symptoms.");}
}
