package com.healthlink.repository;
import com.healthlink.entity.HealthRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface HealthRecordRepository extends JpaRepository<HealthRecord,Long>{List<HealthRecord> findByCategoryOrderByCreatedAtDesc(String category);}
