package application;

import core.Student;

import java.util.List;

public class ListStudentsUseCase {
    private final StudentRepository studentRepository;


    public ListStudentsUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> listarTodosAlunos(){
        return studentRepository.listarTodos();
    }
}
