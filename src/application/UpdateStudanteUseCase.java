package application;

public class UpdateStudanteUseCase {
    private final StudentRepository studentRepository;

    public UpdateStudanteUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public boolean utualizarEstudante(String n_matricula, String novoNome){
        return studentRepository.upadateStudante(n_matricula, novoNome);
    }
}
