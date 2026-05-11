package com.example.attedancemanagementsystem.Service;
import com.example.attedancemanagementsystem.dto.AttendanceRequestdto;
import com.example.attedancemanagementsystem.dto.AttendanceResponsedto;
import java.util.List;
public interface AttendanceService  {

    AttendanceResponsedto addAttendance(AttendanceRequestdto attendanceRequestdto);
    List<AttendanceResponsedto> getAllAttendance();
    AttendanceResponsedto getAttendanceById(Long id);
    AttendanceResponsedto updateAttendance(Long id,AttendanceRequestdto attendanceRequestdto);
    String deleteAttendance(Long id);
    List<AttendanceResponsedto> searchAttendanceByEmployeeName(String employeeName);
}

