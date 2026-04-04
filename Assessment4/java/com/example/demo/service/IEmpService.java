package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Emp;

public interface IEmpService {
	public List<Emp> getAll();
	public Emp getById(int id);
	public void save(Emp emp);
	public void delete(int id);
}
