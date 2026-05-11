package com.example.attedancemanagementsystem.repository;
import com.example.attedancemanagementsystem.entity.Attedance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attedance, Long> {

    List<Attedance> findByEmployeeName(String employeeName);
}

