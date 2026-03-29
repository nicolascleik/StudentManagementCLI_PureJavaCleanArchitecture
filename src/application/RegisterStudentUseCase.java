package application;

import core.Student;

public class RegisterStudentUseCase {
    private final StudentRepository studentRepository;

    public RegisterStudentUseCase(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public void registarEstudante(String nome, String matricula){
        Student estudante = new Student(nome, matricula);

        studentRepository.saveStudante(estudante);
    }
}
