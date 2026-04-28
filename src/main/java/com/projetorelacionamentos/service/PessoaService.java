package com.projetorelacionamentos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetorelacionamentos.entity.Pessoa;
import com.projetorelacionamentos.repository.PessoaRepository;

@Service
public class PessoaService {
	private final PessoaRepository pessoaRepository;

	public PessoaService(PessoaRepository pessoaRepository) {
		this.pessoaRepository = pessoaRepository;
	}
	
	public List<Pessoa> findAllPeople() {
		return pessoaRepository.findAll();
	}
	
	public Pessoa findPersonById(Long id) {
		Optional<Pessoa> existPerson = pessoaRepository.findById(id);
		return existPerson.orElse(null);
	}
	
	public Pessoa savePerson(Pessoa pessoa) {
		return pessoaRepository.save(pessoa);
	}
	
	public Pessoa updatePerson(Long id, Pessoa pessoa) {
		Optional<Pessoa> existPerson = pessoaRepository.findById(id);
		if (existPerson.isPresent()) {
			Pessoa updPerson = existPerson.get();
			BeanUtils.copyProperties(pessoa, updPerson, "id");
			return pessoaRepository.save(updPerson);
		}
		return null;
	}
	
	public boolean deletePerson(Long id) {
		Optional<Pessoa> existPerson = pessoaRepository.findById(id);
		if (existPerson.isPresent()) {
			pessoaRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
