package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Emp;
import com.example.demo.repository.EmpRepository;

@Service
public class EmpService implements IEmpService {

	
	@Autowired
	private EmpRepository repo;
	
	@Override
	public List<Emp> getAll() {
		return repo.findAll();
	}

	@Override
	public Emp getById(int id) {

	    Optional<Emp> opt = repo.findById(id);

	    if (opt.isPresent()) {
	        return opt.get();
	    }

	    return null;
	}

	@Override
	public void save(Emp emp) {
		repo.save(emp);
		
	}

	@Override
	public void delete(int id) {
		repo.deleteById(id);
		
	}

}
