package com.renan.tp3;

import com.renan.tp3.domain.interfaces.repositories.*;
import com.renan.tp3.domain.models.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
@Order(1)
public class DatabaseInitializer implements CommandLineRunner {
    private final PlanoRepository planoRepository;
    private final AlunoRepository alunoRepository;
    private final InstrutorRepository instrutorRepository;
    private final TreinoRepository treinoRepository;
    private final AlunoTreinoRepository alunoTreinoRepository;

    public DatabaseInitializer(
            PlanoRepository planoRepository,
            AlunoRepository alunoRepository,
            InstrutorRepository instrutorRepository,
            TreinoRepository treinoRepository,
            AlunoTreinoRepository alunoTreinoRepository) {
        this.planoRepository = planoRepository;
        this.alunoRepository = alunoRepository;
        this.instrutorRepository = instrutorRepository;
        this.treinoRepository = treinoRepository;
        this.alunoTreinoRepository = alunoTreinoRepository;
    }
    @Override
    @Transactional
    public void run(String... args) {
        if (planoRepository.count() > 0) {
            return;
        }

        loadPlanos();
        loadAlunos();
        loadInstrutores();
        loadTreinos();
        loadAlunoTreinos();
    }

    private void loadPlanos() {
        List<Plano> planos = Arrays.asList(
                criarPlano("BASIC-MONTH", "Plano Básico Mensal", new BigDecimal("89.90")),
                criarPlano("PREMIUM-MONTH", "Plano Premium Mensal", new BigDecimal("149.90")),
                criarPlano("BASIC-YEAR", "Plano Básico Anual", new BigDecimal("899.00")),
                criarPlano("PREMIUM-YEAR", "Plano Premium Anual", new BigDecimal("1499.00"))
        );
        planoRepository.saveAll(planos);
    }

    private void loadAlunos() {
        List<Plano> planos = planoRepository.findAll();

        List<Aluno> alunos = Arrays.asList(
                criarAluno("João Silva", "joao.silva@email.com",
                        LocalDate.of(1995, 3, 15), planos.get(0)),
                criarAluno("Maria Santos", "maria.santos@email.com",
                        LocalDate.of(1998, 7, 22), planos.get(1)),
                criarAluno("Pedro Oliveira", "pedro.oliveira@email.com",
                        LocalDate.of(1992, 11, 30), planos.get(0)),
                criarAluno("Ana Costa", "ana.costa@email.com",
                        LocalDate.of(2000, 1, 10), planos.get(2)),
                criarAluno("Lucas Souza", "lucas.souza@email.com",
                        LocalDate.of(1997, 5, 18), planos.get(1)),
                criarAluno("Julia Pereira", "julia.pereira@email.com",
                        LocalDate.of(1994, 9, 25), planos.get(3)),
                criarAluno("Rafael Lima", "rafael.lima@email.com",
                        LocalDate.of(2001, 12, 3), planos.get(0)),
                criarAluno("Carolina Alves", "carolina.alves@email.com",
                        LocalDate.of(1999, 8, 14), planos.get(1))
        );
        alunoRepository.saveAll(alunos);
    }

    private void loadInstrutores() {
        List<Instrutor> instrutores = Arrays.asList(
                criarInstrutor("Carlos Eduardo", "123456-G/SP", "INST-001"),
                criarInstrutor("Fernanda Oliveira", "234567-G/SP", "INST-002"),
                criarInstrutor("Ricardo Santos", "345678-G/RJ", "INST-003"),
                criarInstrutor("Patricia Lima", "456789-G/MG", "INST-004")
        );
        instrutorRepository.saveAll(instrutores);
    }

    private void loadTreinos() {
        List<Instrutor> instrutores = instrutorRepository.findAll();

        List<Treino> treinos = Arrays.asList(
                criarTreino("Treino A - Superior", "TREINO-A", "Hipertrofia", instrutores.get(0)),
                criarTreino("Treino B - Inferiores", "TREINO-B", "Hipertrofia", instrutores.get(0)),
                criarTreino("Treino Cardio Intenso", "TREINO-C", "Emagrecimento", instrutores.get(1)),
                criarTreino("Treino Funcional", "TREINO-D", "Funcional", instrutores.get(1)),
                criarTreino("Treino Força Máxima", "TREINO-E", "Força", instrutores.get(2)),
                criarTreino("Treino Resistência", "TREINO-F", "Resistência", instrutores.get(2)),
                criarTreino("Treino Alongamento", "TREINO-G", "Flexibilidade", instrutores.get(3)),
                criarTreino("Treino Full Body", "TREINO-H", "Hipertrofia", instrutores.get(0)),
                criarTreino("HIIT Avançado", "TREINO-I", "Emagrecimento", instrutores.get(3)),
                criarTreino("Cross Training", "TREINO-J", "Funcional", instrutores.get(1))
        );
        treinoRepository.saveAll(treinos);
    }

    private void loadAlunoTreinos() {
        List<Aluno> alunos = alunoRepository.findAll();
        List<Treino> treinos = treinoRepository.findAll();

        List<AlunoTreino> alunoTreinos = Arrays.asList(
                criarAlunoTreino(alunos.get(0), treinos.get(0),
                        LocalDate.of(2024, 1, 15), "EM_ANDAMENTO"),
                criarAlunoTreino(alunos.get(0), treinos.get(1),
                        LocalDate.of(2024, 1, 15), "EM_ANDAMENTO"),
                criarAlunoTreino(alunos.get(1), treinos.get(2),
                        LocalDate.of(2024, 2, 1), "CONCLUIDO"),
                criarAlunoTreino(alunos.get(1), treinos.get(3),
                        LocalDate.of(2024, 2, 1), "EM_ANDAMENTO"),
                criarAlunoTreino(alunos.get(2), treinos.get(4),
                        LocalDate.of(2024, 3, 10), "EM_ANDAMENTO"),
                criarAlunoTreino(alunos.get(2), treinos.get(5),
                        LocalDate.of(2024, 3, 10), "CANCELADO"),
                criarAlunoTreino(alunos.get(3), treinos.get(6),
                        LocalDate.of(2024, 4, 5), "CONCLUIDO"),
                criarAlunoTreino(alunos.get(4), treinos.get(7),
                        LocalDate.of(2024, 5, 20), "EM_ANDAMENTO"),
                criarAlunoTreino(alunos.get(4), treinos.get(8),
                        LocalDate.of(2024, 5, 20), "EM_ANDAMENTO"),
                criarAlunoTreino(alunos.get(5), treinos.get(9),
                        LocalDate.of(2024, 6, 1), "EM_ANDAMENTO"),
                criarAlunoTreino(alunos.get(6), treinos.get(0),
                        LocalDate.of(2024, 6, 15), "EM_ANDAMENTO"),
                criarAlunoTreino(alunos.get(6), treinos.get(2),
                        LocalDate.of(2024, 6, 15), "CONCLUIDO"),
                criarAlunoTreino(alunos.get(7), treinos.get(1),
                        LocalDate.of(2024, 7, 1), "EM_ANDAMENTO"),
                criarAlunoTreino(alunos.get(7), treinos.get(4),
                        LocalDate.of(2024, 7, 1), "EM_ANDAMENTO")
        );
        alunoTreinoRepository.saveAll(alunoTreinos);
    }

    // Métodos auxiliares
    private Plano criarPlano(String identificador, String nome, BigDecimal valor) {
        Plano plano = new Plano();
        plano.setIdentificador(identificador);
        plano.setNome(nome);
        plano.setValor(valor);
        return plano;
    }

    private Aluno criarAluno(String nome, String email, LocalDate dataNascimento, Plano plano) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setEmail(email);
        aluno.setDataNascimento(dataNascimento);
        aluno.setPlano(plano);
        aluno.setAtivo(true);
        return aluno;
    }

    private Instrutor criarInstrutor(String nome, String cref, String identificador) {
        Instrutor instrutor = new Instrutor();
        instrutor.setNome(nome);
        instrutor.setCREF(cref);
        instrutor.setIdentificador(identificador);
        return instrutor;
    }

    private Treino criarTreino(String nome, String identificador, String focoPrincipal, Instrutor instrutor) {
        Treino treino = new Treino();
        treino.setNome(nome);
        treino.setIdentificador(identificador);
        treino.setFocoPrincipal(focoPrincipal);
        treino.setInstrutor(instrutor);
        return treino;
    }

    private AlunoTreino criarAlunoTreino(Aluno aluno, Treino treino, LocalDate dataInicio, String statusConclusao) {
        AlunoTreino alunoTreino = new AlunoTreino();
        alunoTreino.setAluno(aluno);
        alunoTreino.setTreino(treino);
        alunoTreino.setDataInicio(dataInicio);
        alunoTreino.setStatusConclusao(statusConclusao);
        return alunoTreino;
    }
}
