package infrastructure;

import application.StudentRepository;
import core.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class InMemoryStudentRepository implements StudentRepository {
    private List<Student> alunos = new ArrayList<>();

    @Override
    public void saveStudante(Student student) {
        alunos.add(student);
    }

    @Override
    public List<Student> listarTodos() {
        return alunos;
    }

    @Override
    public boolean deleteStudent(String n_matricula) {
        return alunos.removeIf(aluno -> aluno.getMatricula().equals(n_matricula));
    }

    @Override
    public boolean upadateStudante(String n_matricula, String novoNome) {
        for(Student aluno : alunos){
            if (Objects.equals(aluno.getMatricula(), n_matricula)){
                aluno.setNome(novoNome);
                return true;
            }
        }
        return false;
    }


}
