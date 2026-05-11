package com.example.attedancemanagementsystem.Controller;
import com.example.attedancemanagementsystem.dto.AttendanceRequestdto;
import com.example.attedancemanagementsystem.dto.AttendanceResponsedto;
import com.example.attedancemanagementsystem.Service.AttendanceService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class Attedancecontroller {
    private AttendanceService attendanceService;

    public Attedancecontroller(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    public AttendanceResponsedto addAttendance(@RequestBody AttendanceRequestdto attendanceRequestdto) {
        return attendanceService.addAttendance(attendanceRequestdto);
    }

    @GetMapping
    public List<AttendanceResponsedto> getAllAttendance() {
        return attendanceService.getAllAttendance();
    }

    @GetMapping("/{id}")
    public AttendanceResponsedto getAttendanceById(@PathVariable Long id) {
        return attendanceService.getAttendanceById(id);
    }

    @PutMapping("/{id}")
    public AttendanceResponsedto updateAttendance(
            @PathVariable Long id,
            @RequestBody AttendanceRequestdto attendanceRequestdto) {
        return attendanceService.updateAttendance(id, attendanceRequestdto);
    }

    @DeleteMapping("/{id}")
    public String deleteAttendance(@PathVariable Long id) {
        return attendanceService.deleteAttendance(id);
    }

    @GetMapping("/search")
    public List<AttendanceResponsedto> searchAttendanceByEmployeeName(@RequestParam String employeeName) {
        return attendanceService.searchAttendanceByEmployeeName(employeeName);
    }
}