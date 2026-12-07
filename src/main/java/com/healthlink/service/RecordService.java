package com.healthlink.service;
import com.fasterxml.jackson.core.type.TypeReference;import com.fasterxml.jackson.databind.ObjectMapper;
import com.healthlink.entity.HealthRecord;import com.healthlink.repository.HealthRecordRepository;
import org.springframework.stereotype.Service;import java.util.*;
@Service
public class RecordService {
 private final HealthRecordRepository repo;private final ObjectMapper mapper;
 private static final Set<String> TYPES=Set.of("appointments","doctors","patients","vitals");
 public RecordService(HealthRecordRepository r,ObjectMapper m){repo=r;mapper=m;}
 public List<Map<String,Object>> list(String type){check(type);return repo.findByCategoryOrderByCreatedAtDesc(type).stream().map(this::decode).toList();}
 public Map<String,Object> create(String type,Map<String,Object> data){check(type);validate(type,data);try{HealthRecord r=new HealthRecord();r.setCategory(type);r.setPayload(mapper.writeValueAsString(data));return decode(repo.save(r));}catch(Exception e){throw new IllegalArgumentException("Unable to save record.");}}
 public Map<String,Object> update(String type,Long id,Map<String,Object> data){check(type);HealthRecord r=repo.findById(id).filter(x->x.getCategory().equals(type)).orElseThrow(()->new NoSuchElementException("Record not found"));validate(type,data);try{r.setPayload(mapper.writeValueAsString(data));return decode(repo.save(r));}catch(Exception e){throw new IllegalArgumentException("Unable to update record.");}}
 public void delete(String type,Long id){check(type);HealthRecord r=repo.findById(id).filter(x->x.getCategory().equals(type)).orElseThrow(()->new NoSuchElementException("Record not found"));repo.delete(r);}
 private void check(String t){if(!TYPES.contains(t))throw new IllegalArgumentException("Unsupported record type.");}
 private void validate(String type,Map<String,Object> d){if(d==null||d.isEmpty())throw new IllegalArgumentException("Record details are required.");if(type.equals("appointments")&&(!d.containsKey("patientName")||!d.containsKey("doctorName")||!d.containsKey("appointmentDate")))throw new IllegalArgumentException("Patient, doctor and appointment date are required.");}
 private Map<String,Object> decode(HealthRecord r){try{Map<String,Object> m=mapper.readValue(r.getPayload(),new TypeReference<>(){});m.put("id",r.getId());m.put("createdAt",r.getCreatedAt());return m;}catch(Exception e){return Map.of("id",r.getId());}}
}
