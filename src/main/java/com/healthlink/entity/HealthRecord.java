package com.healthlink.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="health_records",indexes=@Index(name="idx_record_category",columnList="category"))
public class HealthRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=40) private String category;
 @Lob @Column(nullable=false) private String payload;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getPayload(){return payload;} public void setPayload(String v){payload=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
