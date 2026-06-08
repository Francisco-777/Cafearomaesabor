package com.cafearomaesabor.repository;

import com.cafearomaesabor.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    // Buscar funcionário por CPF
    Optional<Funcionario> findByCpf(String cpf);

    // Buscar funcionário por email
    Optional<Funcionario> findByEmail(String email);

    // Listar todos os funcionários ativos
    List<Funcionario> findByAtivoTrue();

    // Listar todos os funcionários inativos
    List<Funcionario> findByAtivoFalse();

    // Buscar funcionários por nome (case-insensitive)
    List<Funcionario> findByNomeContainingIgnoreCase(String nome);

    // Buscar funcionários por cargo
    List<Funcionario> findByCargo(String cargo);

    // Contar funcionários ativos
    long countByAtivoTrue();

}

