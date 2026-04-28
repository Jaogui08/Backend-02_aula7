package com.projetorelacionamentos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetorelacionamentos.entity.Telefone;
import com.projetorelacionamentos.repository.TelefoneRepository;

@Service
public class TelefoneService {
	private final TelefoneRepository telefoneRepository;

	public TelefoneService(TelefoneRepository telefoneRepository) {
		this.telefoneRepository = telefoneRepository;
	}
	
	public List<Telefone> findAllPhones() {
		return telefoneRepository.findAll();
	}
	
	public Telefone findPhoneById(Long id) {
		Optional<Telefone> existPhone = telefoneRepository.findById(id);
		return existPhone.orElse(null);
	}
	
	public Telefone savePhone(Telefone telefone) {
		return telefoneRepository.save(telefone);
	}
	
	public Telefone updatePhone(Long id, Telefone telefone) {
		Optional<Telefone> existPhone = telefoneRepository.findById(id);
		if (existPhone.isPresent()) {
			Telefone updPhone = existPhone.get();
			BeanUtils.copyProperties(telefone, updPhone, "id");
			return telefoneRepository.save(updPhone);
		}
		return null;
	}
	
	public boolean deletePhone(Long id) {
		Optional<Telefone> existPhone = telefoneRepository.findById(id);
		if (existPhone.isPresent()) {
			telefoneRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
