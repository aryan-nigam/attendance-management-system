package com.example.attedancemanagementsystem.Service;
import com.example.attedancemanagementsystem.entity.Attedance;
import com.example.attedancemanagementsystem.dto.AttendanceRequestdto;
import com.example.attedancemanagementsystem.dto.AttendanceResponsedto;
import com.example.attedancemanagementsystem.exception.ResourceNotFoundException;
import com.example.attedancemanagementsystem.repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class AttendanceServiceImpl implements AttendanceService{
    private AttendanceRepository attendanceRepository;
    public AttendanceServiceImpl(AttendanceRepository attendanceRepository)
    {
        this.attendanceRepository=attendanceRepository;
    }
    @Override
    public AttendanceResponsedto addAttendance(AttendanceRequestdto attendanceRequestdto) {
        Attedance attendance = new Attedance();
        attendance.setEmployeeName(attendanceRequestdto.getEmployeeName());
        attendance.setEmployeeId(attendanceRequestdto.getEmployeeId());
        attendance.setDate(attendanceRequestdto.getDate());
        attendance.setStatus(attendanceRequestdto.getStatus());
        attendance.setWorkingHours(attendanceRequestdto.getWorkingHours());

        Attedance savedAttendance = attendanceRepository.save(attendance);

        return convertToResponseDto(savedAttendance);
    }
    @Override
    public List<AttendanceResponsedto> getAllAttendance(){
        List<Attedance>attedanceList=attendanceRepository.findAll();
        List<AttendanceResponsedto> responseList = new ArrayList<>();
        for (Attedance attendance : attedanceList) {
            responseList.add(convertToResponseDto(attendance));
        }
        return responseList;
    }
    @Override
    public AttendanceResponsedto getAttendanceById(Long id){
        Attedance attendance = attendanceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Attendance not found with id: " + id));

        return convertToResponseDto(attendance);
    }
    @Override
    public AttendanceResponsedto updateAttendance(Long id, AttendanceRequestdto attendanceRequestdto){
        Attedance attendance = attendanceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Attendance not found with id: " + id));
        attendance.setEmployeeName(attendanceRequestdto.getEmployeeName());
        attendance.setEmployeeId(attendanceRequestdto.getEmployeeId());
        attendance.setDate(attendanceRequestdto.getDate());
        attendance.setStatus(attendanceRequestdto.getStatus());
        attendance.setWorkingHours(attendanceRequestdto.getWorkingHours());

        Attedance updatedAttendance = attendanceRepository.save(attendance);

        return convertToResponseDto(updatedAttendance);
    }
    @Override
    public String deleteAttendance(Long id) {

        Attedance attendance = attendanceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Attendance not found with id: " + id));

        attendanceRepository.delete(attendance);

        return "Attendance deleted successfully";
    }
    @Override
    public List<AttendanceResponsedto> searchAttendanceByEmployeeName(String employeeName) {

        List<Attedance> attendanceList = attendanceRepository.findByEmployeeName(employeeName);

        List<AttendanceResponsedto> responseList = new ArrayList<>();

        for (Attedance attendance : attendanceList) {
            responseList.add(convertToResponseDto(attendance));
        }
        return responseList;
    }
    private AttendanceResponsedto convertToResponseDto(Attedance attendance) {

        AttendanceResponsedto attendanceResponsedto = new AttendanceResponsedto();

        attendanceResponsedto.setId(attendance.getId());
        attendanceResponsedto.setEmployeeName(attendance.getEmployeeName());
        attendanceResponsedto.setEmployeeId(attendance.getEmployeeId());
        attendanceResponsedto.setDate(attendance.getDate());
        attendanceResponsedto.setStatus(attendance.getStatus());
        attendanceResponsedto.setWorkingHours(attendance.getWorkingHours());

        return attendanceResponsedto;
    }
}

