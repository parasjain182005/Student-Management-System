package in.strikes.crudSpringBootDemo_12.service;

import in.strikes.crudSpringBootDemo_12.entity.Student;
import in.strikes.crudSpringBootDemo_12.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // create
    public Student createStudent(Student studentReq){
        studentReq.setDeleted(false);
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    public Student getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedFalse(id);
        if(studentResp.isPresent()){
            return studentResp.get();
        }
        return null;
    }

    public List<Student> getAllStudent() {
        List<Student> studentList = studentRepository.findAllByDeletedFalse();
        return studentList;
    }

    public Student updateStudent(Long id, Student studentReq) {
        Optional<Student> existingStu = studentRepository.findById(id);
        if(existingStu.isEmpty()){
            return null;
        }

        Student stuToSave = existingStu.get();

        stuToSave.setName(studentReq.getName());
        stuToSave.setAge(studentReq.getAge());
        stuToSave.setRollNo(studentReq.getRollNo());
        stuToSave.setSubject(studentReq.getSubject());
        stuToSave.setEmail(studentReq.getEmail());

        stuToSave.setDeleted(false);
        return studentRepository.save(stuToSave);
    }

    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);

        if(!isStudent){
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }

    public Boolean deleteStudentSoftly(Long id) {
        Optional<Student> existingStudent =
                studentRepository.findByIdAndDeletedFalse(id);
        if(existingStudent.isEmpty()){
            return false;
        }
        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);
        return true;
    }
}
