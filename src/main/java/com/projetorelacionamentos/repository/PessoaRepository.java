package com.projetorelacionamentos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetorelacionamentos.entity.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long>{

}
