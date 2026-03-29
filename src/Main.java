import application.DeleteStudanteUseCase;
import application.ListStudentsUseCase;
import application.RegisterStudentUseCase;
import application.UpdateStudanteUseCase;
import core.Student;
import infrastructure.InMemoryStudentRepository;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        InMemoryStudentRepository listaDeEstudantesSalvaEmMemoria = new InMemoryStudentRepository();

        RegisterStudentUseCase resgistadorDeEstudante = new RegisterStudentUseCase(listaDeEstudantesSalvaEmMemoria);
        ListStudentsUseCase listarEstudantes = new ListStudentsUseCase(listaDeEstudantesSalvaEmMemoria);
        DeleteStudanteUseCase deleteStudanteUseCase = new DeleteStudanteUseCase(listaDeEstudantesSalvaEmMemoria);
        UpdateStudanteUseCase updateStudanteUseCase = new UpdateStudanteUseCase(listaDeEstudantesSalvaEmMemoria);

        resgistadorDeEstudante.registarEstudante("Nicolas", "1151");
        resgistadorDeEstudante.registarEstudante("Alane", "1220");

        List<Student> todosOsAlunos = listarEstudantes.listarTodosAlunos();

        for (Student aluno : todosOsAlunos){
            System.out.println("Nome: " + aluno.getNome() + " | Matrícula: " + aluno.getMatricula());
        }

        deleteStudanteUseCase.deletarEstudante("1151");

        updateStudanteUseCase.utualizarEstudante("1220", "Alane Yuki");
    }
}