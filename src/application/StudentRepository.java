package application;

import core.Student;
import java.util.List;

public interface StudentRepository {
    public void saveStudante(Student student);
    List<Student> listarTodos();
    boolean deleteStudent(String n_matricula);
    boolean upadateStudante(String n_matricula, String novoNome);
}
