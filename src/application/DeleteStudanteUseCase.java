package application;

import core.Student;

public class DeleteStudanteUseCase {
    private final StudentRepository studentRepository;

    public DeleteStudanteUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public boolean deletarEstudante(String n_matricula){
        return studentRepository.deleteStudent(n_matricula);
    }
}
